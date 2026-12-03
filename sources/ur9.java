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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class ur9 extends FrameLayout implements ptb, yrb {
    public rr9 E;
    public boolean F;
    public boolean G;
    public om9 H;
    public String I;
    public int J;
    public kg9 K;
    public Drawable L;
    public se4 M;
    public final RectF N;
    public boolean O;
    public int P;
    public hl Q;
    public int R;
    public int S;
    public boolean T;
    public Drawable U;
    public int V;
    public boolean W;
    public final stb a;
    public final Paint a0;
    public final LinearLayout b;
    public final View c;
    public final t8 d;
    public final yv8 e;
    public final nl9 f;
    public final nl9 h;
    public boolean n;
    public final ArrayList r;
    public LinearLayout s;
    public TextView w;
    public ImageView x;
    public kl0 y;

    public ur9(Context context, stb stbVar) {
        super(context);
        this.r = new ArrayList();
        this.N = new RectF();
        this.R = -1;
        this.S = -1;
        final byte b = 1;
        this.a0 = new Paint(1);
        this.a = stbVar;
        setPadding(pl.M(16.0f), pl.M(5.0f), pl.M(16.0f), pl.M(4.66f));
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
        t8Var.setPaddingRelative(pl.M(6.0f), 0, 0, 0);
        t8Var.setSingleLine(true);
        t8Var.setIncludeFontPadding(false);
        t8Var.setTextSize(1, 16.0f);
        linearLayout.addView(t8Var, sye.o(18, -2));
        yv8 yv8Var = new yv8(context, stbVar);
        this.e = yv8Var;
        yv8Var.setVisibility(8);
        yv8Var.setOnClickListener(new mr9(this, b2));
        linearLayout.addView(yv8Var, sye.o(18, -2));
        nl9 nl9Var = new nl9(context, stbVar);
        this.f = nl9Var;
        nl9Var.setPadding(pl.M(2.0f), 0, pl.M(2.0f), 0);
        nl9Var.setListener(new pr9(this));
        nl9Var.setDelegate(new yv3(this) { // from class: nr9
            public final /* synthetic */ ur9 b;

            {
                this.b = this;
            }

            @Override // yv3
            public final void o() {
                byte b3 = b2;
                ur9 ur9Var = this.b;
                switch (b3) {
                    case 0:
                        if (!ur9Var.T && ur9Var.y != null) {
                            ur9Var.K();
                            ur9.b(ur9Var.y.b, ur9Var.f.getText());
                            rr9 rr9Var = ur9Var.E;
                            if (rr9Var != null) {
                                ((hn9) rr9Var).a.d4();
                                break;
                            }
                        }
                        break;
                    default:
                        if (ur9Var.y != null) {
                            ur9Var.v();
                            rr9 rr9Var2 = ur9Var.E;
                            if (rr9Var2 != null) {
                                ((hn9) rr9Var2).a.d4();
                                break;
                            }
                        }
                        break;
                }
            }
        });
        nl9Var.setOnFocusChangeListener(new st0(this, (byte) 17));
        linearLayout.addView(nl9Var, sye.l(1.0f, 0, -2));
        addView(linearLayout, sye.e(-1, -2, 51));
        nl9 nl9Var2 = new nl9(context, stbVar);
        this.h = nl9Var2;
        nl9Var2.setPadding(pl.M(2.0f), pl.M(2.0f), pl.M(2.0f), pl.M(1.0f));
        nl9Var2.setAllowNewlines(false);
        nl9Var2.setInputType(147457);
        nl9Var2.setListener(new qr9(this));
        nl9Var2.setDelegate(new yv3(this) { // from class: nr9
            public final /* synthetic */ ur9 b;

            {
                this.b = this;
            }

            @Override // yv3
            public final void o() {
                byte b3 = b;
                ur9 ur9Var = this.b;
                switch (b3) {
                    case 0:
                        if (!ur9Var.T && ur9Var.y != null) {
                            ur9Var.K();
                            ur9.b(ur9Var.y.b, ur9Var.f.getText());
                            rr9 rr9Var = ur9Var.E;
                            if (rr9Var != null) {
                                ((hn9) rr9Var).a.d4();
                                break;
                            }
                        }
                        break;
                    default:
                        if (ur9Var.y != null) {
                            ur9Var.v();
                            rr9 rr9Var2 = ur9Var.E;
                            if (rr9Var2 != null) {
                                ((hn9) rr9Var2).a.d4();
                                break;
                            }
                        }
                        break;
                }
            }
        });
        nl9Var2.setVisibility(8);
        addView(nl9Var2, sye.e(-1, -2, 51));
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
        pageBlock.text = wr9.f(charSequence);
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
        kl0 kl0Var = this.y;
        if (kl0Var != null) {
            TL_iv.PageBlock pageBlock = kl0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockHeading1) {
                return qf6.M0(kl0Var.p ? 2131753999 : 2131754015, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockHeading2) {
                return qf6.M0(2131754014, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockHeading3) {
                return qf6.M0(2131754013, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockHeading4) {
                return qf6.M0(2131754012, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockHeading5) {
                return qf6.M0(2131754011, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockHeading6) {
                return qf6.M0(2131754010, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                return qf6.M0(2131754004, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                return qf6.M0(2131754001, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                return qf6.M0(2131754001, null);
            }
            if (kl0Var.q) {
                return qf6.M0(2131754000, null);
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

    public static boolean j(nl9 nl9Var, int i, int i2, int i3, int i4) {
        return nl9Var.length() == 0 && i3 >= i && i3 <= nl9Var.getWidth() + i && i4 >= i2 && i4 <= nl9Var.getHeight() + i2;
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

    public static tr9 q(kl0 kl0Var, String str) {
        int i;
        int i2;
        char charAt;
        char charAt2;
        if (str == null || kl0Var == null) {
            return null;
        }
        String trim = str.trim();
        int i3 = 2;
        if (trim.length() == 3 && (((charAt2 = trim.charAt(0)) == '-' || charAt2 == '*' || charAt2 == '_') && trim.charAt(1) == charAt2 && trim.charAt(2) == charAt2)) {
            return new tr9(new TL_iv.pageBlockDivider(), 0, 0);
        }
        String lowerCase = trim.toLowerCase();
        if (lowerCase.length() == 3 && lowerCase.charAt(0) == '/' && lowerCase.charAt(1) == 'h' && (charAt = lowerCase.charAt(2)) >= '1' && charAt <= '6') {
            return new tr9(u(charAt - '0'), kl0Var.c, kl0Var.d);
        }
        if (lowerCase.equals("/code") || lowerCase.equals("/pre") || lowerCase.equals("/preformatted")) {
            return new tr9(new TL_iv.pageBlockPreformatted(), 0, 0);
        }
        if (lowerCase.equals("/footer")) {
            return new tr9(new TL_iv.pageBlockFooter(), 0, 0);
        }
        if (lowerCase.equals("/quote") || lowerCase.equals("/blockquote")) {
            TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
            pageblockblockquote.caption = new TL_iv.textEmpty();
            return new tr9(pageblockblockquote, 0, 0);
        }
        if (lowerCase.equals("/pullquote")) {
            TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
            pageblockpullquote.caption = new TL_iv.textEmpty();
            return new tr9(pageblockpullquote, 0, 0);
        }
        if (!lowerCase.equals("/table") && !lowerCase.startsWith("/table ")) {
            return null;
        }
        if (lowerCase.length() > 7) {
            String trim2 = lowerCase.substring(7).trim();
            int indexOf = trim2.indexOf(es7.E1);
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
                return new tr9(t(i3, i), 0, 0);
            }
        }
        i = 2;
        return new tr9(t(i3, i), 0, 0);
    }

    public static tr9 r(kl0 kl0Var, String str) {
        int length;
        char charAt;
        if (kl0Var == null || str == null || (length = str.length()) < 2) {
            return null;
        }
        int i = length - 1;
        if (str.charAt(i) != ' ') {
            return null;
        }
        TL_iv.PageBlock pageBlock = kl0Var.b;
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
            return new tr9(u(i2), kl0Var.c, kl0Var.d);
        }
        if (!z) {
            return null;
        }
        if (kl0Var.c == 0 && length == 2) {
            char charAt2 = str.charAt(0);
            if (charAt2 == '-' || charAt2 == '*' || charAt2 == '+') {
                TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                c(pageblockparagraph, "");
                return new tr9(pageblockparagraph, 1, 0);
            }
            if (charAt2 == '|') {
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                return new tr9(pageblockblockquote, 0, 0);
            }
        }
        if (kl0Var.c == 0 && length == 3 && str.charAt(0) == '[' && str.charAt(1) == ']') {
            return s(false);
        }
        if (kl0Var.c == 0 && length == 4 && str.charAt(0) == '[' && str.charAt(2) == ']') {
            char charAt3 = str.charAt(1);
            if (charAt3 == ' ') {
                return s(false);
            }
            if (charAt3 == 'x' || charAt3 == 'X') {
                return s(true);
            }
        }
        if (kl0Var.c == 0 && length == 3 && Character.isDigit(str.charAt(0)) && ((charAt = str.charAt(1)) == '.' || charAt == ')')) {
            TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
            c(pageblockparagraph2, "");
            return new tr9(pageblockparagraph2, 1, 1);
        }
        if (kl0Var.c != 0 || length != 4) {
            return null;
        }
        char charAt4 = str.charAt(0);
        if ((charAt4 == '-' || charAt4 == '*' || charAt4 == '_') && str.charAt(1) == charAt4 && str.charAt(2) == charAt4) {
            return new tr9(new TL_iv.pageBlockDivider(), 0, 0);
        }
        if (charAt4 == '`' && str.charAt(1) == '`' && str.charAt(2) == '`') {
            return new tr9(new TL_iv.pageBlockPreformatted(), 0, 0);
        }
        return null;
    }

    public static tr9 s(boolean z) {
        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
        c(pageblockparagraph, "");
        return new tr9(pageblockparagraph, 1, 0, true, z);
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
                pagetablerow.cells.add(xob.f());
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

    public static boolean x(nl9 nl9Var, int i, int i2, int i3, int i4) {
        int lineForVertical;
        Layout layout = nl9Var.getLayout();
        if (layout != null && nl9Var.length() != 0) {
            int paddingLeft = i3 - (nl9Var.getPaddingLeft() + i);
            int paddingTop = i4 - (nl9Var.getPaddingTop() + i2);
            if (paddingTop >= 0 && paddingTop < layout.getHeight() && (lineForVertical = layout.getLineForVertical(paddingTop)) >= 0 && lineForVertical < layout.getLineCount()) {
                int M = pl.M(24.0f);
                int max = Math.max(0, (nl9Var.getWidth() - nl9Var.getPaddingLeft()) - nl9Var.getPaddingRight());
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
        return wr9.l(pageBlock.text);
    }

    public static SpannableStringBuilder z(TL_iv.PageBlock pageBlock) {
        if (pageBlock == null) {
            return null;
        }
        return wr9.r(pageBlock.text, pageBlock, true);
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
        kl0 kl0Var = this.y;
        byte b = 1;
        if (kl0Var != null) {
            TL_iv.PageBlock pageBlock = kl0Var.b;
            if ((pageBlock instanceof TL_iv.pageBlockPreformatted) && !TextUtils.isEmpty(((TL_iv.pageBlockPreformatted) pageBlock).language)) {
                om9 om9Var = new om9(this, b);
                this.H = om9Var;
                postDelayed(om9Var, 100L);
                return;
            }
        }
        this.J++;
        Editable text = this.f.getText();
        if (text != null) {
            for (wl2 wl2Var : (wl2[]) text.getSpans(0, text.length(), wl2.class)) {
                text.removeSpan(wl2Var);
            }
        }
        this.I = null;
    }

    public final void C(vk9 vk9Var) {
        if (this.E == null || this.y == null || vk9Var == null) {
            return;
        }
        List<String> list = vk9Var.c;
        if (list.isEmpty()) {
            return;
        }
        for (String str : list) {
            int p = p(str);
            if (p != 0) {
                ((hn9) this.E).c(this.y, p);
                return;
            }
            tr9 q = q(this.y, str);
            if (q == null) {
                q = r(this.y, en4.o(str, " "));
            }
            if (q != null) {
                ((hn9) this.E).d(this.y, q.a, q.b, q.c, q.d, q.e);
                return;
            }
        }
    }

    public final void D(Editable editable) {
        kl0 kl0Var = this.y;
        if (kl0Var != null && xn9.F3(kl0Var.b) && op8.A(editable)) {
            nl9 nl9Var = this.f;
            Paint.FontMetricsInt fontMetricsInt = nl9Var.getPaint().getFontMetricsInt();
            int max = Math.max(1, Math.round((nl9Var.getTextSize() * 0.85f) / 1.2f));
            for (qx3 qx3Var : (qx3[]) editable.getSpans(0, editable.length(), qx3.class)) {
                qx3Var.b = 0.85f;
            }
            for (pm pmVar : (pm[]) editable.getSpans(0, editable.length(), pm.class)) {
                pmVar.replaceFontMetrics(fontMetricsInt);
                pmVar.setSize(max);
            }
        }
    }

    public final void F() {
        rr9 rr9Var;
        kl0 kl0Var = this.y;
        if (kl0Var == null || kl0Var.c <= 0 || (rr9Var = this.E) == null) {
            return;
        }
        int b = ((hn9) rr9Var).b(kl0Var);
        int a = ((hn9) this.E).a(this.y);
        kl0 kl0Var2 = this.y;
        if (kl0Var2.n) {
            b = kl0Var2.l <= 0 ? 0 : pl.M(((r0 - 1) << 4) + 10);
        }
        kl0 kl0Var3 = this.y;
        if (kl0Var3.o) {
            a = kl0Var3.m <= 0 ? 0 : pl.M(((r1 - 1) << 4) + 10);
        }
        if (b == getPaddingTop() && a == getPaddingBottom()) {
            return;
        }
        setPadding(getPaddingLeft(), b, getPaddingRight(), a);
    }

    public final void G() {
        kl0 kl0Var = this.y;
        nl9 nl9Var = this.f;
        nl9 nl9Var2 = this.h;
        if (kl0Var != null && n(kl0Var.b) && (nl9Var.length() > 0 || nl9Var2.length() > 0)) {
            if (nl9Var2.getVisibility() != 0) {
                nl9Var2.setVisibility(0);
                requestLayout();
                return;
            }
            return;
        }
        if (nl9Var2.getVisibility() != 8) {
            if (nl9Var2.isFocused()) {
                nl9Var.requestFocus();
            }
            nl9Var2.setVisibility(8);
            requestLayout();
        }
    }

    public final void H() {
        int i;
        Layout layout;
        int lineStart;
        nl9 nl9Var = this.f;
        if (nl9Var.getText() != null) {
            Editable text = nl9Var.getText();
            int i2 = -1;
            if (!m() || !((TL_iv.pageBlockBlockquote) this.y.b).collapsed || (layout = nl9Var.getLayout()) == null || layout.getLineCount() <= 3 || (lineStart = layout.getLineStart(3)) >= (i = text.length())) {
                i = -1;
            } else {
                i2 = lineStart;
            }
            if (i2 == this.R && i == this.S) {
                return;
            }
            this.T = true;
            try {
                hl hlVar = this.Q;
                if (hlVar != null) {
                    text.removeSpan(hlVar);
                }
                if (i2 >= 0) {
                    hl hlVar2 = this.Q;
                    if (hlVar2 == null) {
                        hlVar2 = new hl(this, (byte) 2);
                        this.Q = hlVar2;
                    }
                    text.setSpan(hlVar2, i2, i, 33);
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
        nl9 nl9Var = this.h;
        if (nl9Var != null) {
            nl9Var.updateColors();
        }
        int i = wtb.G6;
        stb stbVar = this.a;
        this.d.setTextColor(wtb.v0(i, stbVar));
        if (this.L != null) {
            int v0 = wtb.v0(wtb.Fi, stbVar);
            Drawable drawable = this.L;
            if (drawable != this.U || v0 != this.V) {
                this.U = drawable;
                this.V = v0;
                drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            }
        }
        kg9 kg9Var = this.K;
        if (kg9Var != null) {
            k4f.a(kg9Var, stbVar);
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
            pl.D2(linearLayout);
            this.s = null;
        }
        if (this.s == null) {
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            this.s = linearLayout2;
            linearLayout2.setOrientation(0);
            LinearLayout linearLayout3 = this.s;
            int i = wtb.i6;
            uub.R(linearLayout3, wtb.Y(wtb.v0(i, this.a), pl.M(3.0f), pl.M(3.0f)), null, uub.M(i), this.a);
            this.s.setPadding(pl.M(6.0f), pl.M(2.0f), pl.M(2.0f), pl.M(2.0f));
            addView(this.s, sye.d(-2, -2.0f, 53, 0.0f, -15.0f, -5.0f, 0.0f));
            TextView textView = new TextView(getContext());
            this.w = textView;
            byte b = 1;
            textView.setTextSize(1, 12.0f);
            this.w.setGravity(17);
            this.s.addView(this.w, sye.t(-2, -2, 16, 0, 0, 0, 0));
            ImageView imageView = new ImageView(getContext());
            this.x = imageView;
            imageView.setImageResource(R.drawable.arrows_select);
            this.s.addView(this.x, sye.s(16, 16, 16, 0.0f, 0.66f, 0.0f, 0.0f));
            ds8 ds8Var = dm2.a;
            synchronized (ds8Var.a) {
                if (!ds8Var.f) {
                    ds8Var.b.execute(new yr8(ds8Var, (byte) 1));
                }
            }
            this.s.setOnClickListener(new mr9(this, b));
            this.s.setOnLongClickListener(new or9());
        }
        String str = ((TL_iv.pageBlockPreformatted) pageBlock).language;
        int i2 = wtb.G6;
        wtb.p1(TextUtils.isEmpty(str) ? 0.5f : 0.75f, wtb.v0(i2, this.a));
        qub K = uub.K(TextUtils.isEmpty(str) ? 0.5f : 0.75f, i2);
        ImageView imageView2 = this.x;
        stb stbVar = this.a;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        int i3 = K.a;
        float f = K.d;
        int P = uub.P(i3, -1, 2, f, stbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView2.setColorFilter(porterDuffColorFilter);
        uub.N(imageView2, 5, i3, -1, 2, f, stbVar, P, porterDuffColorFilter).h = mode;
        uub.Y(this.w, K, this.a);
        boolean isEmpty = TextUtils.isEmpty(str);
        TextView textView2 = this.w;
        if (isEmpty) {
            textView2.setText(qf6.M0(2131754002, null));
        } else {
            textView2.setText(r87.b(str));
        }
        this.s.setVisibility(0);
    }

    public final void K() {
        kl0 kl0Var = this.y;
        boolean z = false;
        if (kl0Var != null && kl0Var.d > 0) {
            nl9 nl9Var = this.f;
            if (nl9Var.length() > 0 && (nl9Var.c(0, 1) & 1) != 0) {
                z = true;
            }
        }
        this.d.setTypeface(z ? pl.o() : null);
        kl0 kl0Var2 = this.y;
        if (kl0Var2 == null || kl0Var2.d <= 0) {
            return;
        }
        a(kl0Var2);
    }

    public final void a(kl0 kl0Var) {
        int e;
        int i;
        kl0 kl0Var2;
        int i2;
        int i3 = kl0Var.c;
        yv8 yv8Var = this.e;
        t8 t8Var = this.d;
        View view = this.c;
        if (i3 <= 0) {
            view.setVisibility(8);
            t8Var.setVisibility(8);
            yv8Var.setVisibility(8);
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        layoutParams.width = pl.M(24.0f) * (i3 - 1);
        view.setLayoutParams(layoutParams);
        view.setVisibility(i3 > 1 ? 0 : 8);
        if (kl0Var.e) {
            t8Var.setVisibility(8);
            yv8Var.setVisibility(0);
            ((CheckBoxBase) yv8Var.b).f(-1, kl0Var.f, false);
            return;
        }
        yv8Var.setVisibility(8);
        t8Var.setVisibility(0);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) t8Var.getLayoutParams();
        if (kl0Var.d == 0) {
            e = pl.M(18.0f);
        } else {
            rr9 rr9Var = this.E;
            if (rr9Var != null) {
                TextPaint paint = t8Var.getPaint();
                ArrayList arrayList = ((hn9) rr9Var).a.t3;
                int indexOf = arrayList.indexOf(kl0Var);
                if (indexOf < 0 || (i = kl0Var.c) <= 0 || kl0Var.d <= 0) {
                    e = x07.e(10.0f, (int) Math.ceil(paint.measureText(ep9.k(new StringBuilder(), kl0Var.d, "."))), pl.M(28.0f));
                } else {
                    int i4 = indexOf;
                    while (i4 > 0) {
                        kl0 kl0Var3 = (kl0) arrayList.get(i4 - 1);
                        int i5 = kl0Var3.c;
                        if (i5 < i || (i5 == i && kl0Var3.d <= 0)) {
                            break;
                        } else {
                            i4--;
                        }
                    }
                    int i6 = indexOf + 1;
                    while (i6 < arrayList.size() && (i2 = (kl0Var2 = (kl0) arrayList.get(i6)).c) >= i && (i2 != i || kl0Var2.d > 0)) {
                        i6++;
                    }
                    Paint paint2 = new Paint(paint);
                    paint2.setTypeface(pl.o());
                    float f = 0.0f;
                    while (i4 < i6) {
                        kl0 kl0Var4 = (kl0) arrayList.get(i4);
                        if (kl0Var4.c == i && kl0Var4.d > 0) {
                            f = Math.max(f, paint2.measureText(kl0Var4.d + "."));
                        }
                        i4++;
                    }
                    e = x07.e(10.0f, (int) Math.ceil(f), pl.M(28.0f));
                }
            } else {
                int M = pl.M(28.0f);
                TextPaint paint3 = t8Var.getPaint();
                e = x07.e(10.0f, (int) Math.ceil(paint3.measureText(kl0Var.d + ".")), M);
            }
        }
        if (layoutParams2.width != e) {
            layoutParams2.width = e;
            t8Var.setLayoutParams(layoutParams2);
        }
        t8Var.setText(kl0Var.d == 0 ? "" : ep9.k(new StringBuilder(), kl0Var.d, "."));
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.Fi));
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
    public final void d(kl0 kl0Var, rr9 rr9Var, boolean z) {
        float f;
        float f2;
        kl0 kl0Var2;
        int c;
        boolean z2;
        boolean n;
        SpannableStringBuilder spannableStringBuilder;
        this.y = kl0Var;
        this.E = rr9Var;
        this.F = z;
        this.S = -1;
        this.R = -1;
        TL_iv.PageBlock pageBlock = kl0Var.b;
        nl9 nl9Var = this.f;
        nl9Var.setBlock(pageBlock);
        TL_iv.PageBlock pageBlock2 = kl0Var.b;
        int i = mka.R0;
        nl9Var.setCenterEmptyHint(false);
        nl9Var.setHint(getHint());
        nl9Var.setTextColorKey(wtb.G6);
        nl9Var.setLineSpacing(0.0f, 1.0f);
        if (pageBlock2 instanceof TL_iv.pageBlockPreformatted) {
            f = 8.0f;
            setPadding(pl.M(16.0f), pl.M(31.0f), pl.M(16.0f), pl.M(19.0f));
            nl9Var.setInputType(655505);
            nl9Var.setAllowNewlines(true);
            nl9Var.setSoftEnterNewline(false);
            nl9Var.setGravity(8388659);
            nl9Var.setTextSize(1, i - 1);
            nl9Var.setTypeface(Typeface.MONOSPACE);
            nl9Var.setLineSpacing(nl9Var.getPaint().getFontSpacing() * 0.3f, 1.0f);
            nl9Var.setAccentHint(false);
        } else {
            f = 8.0f;
            if (pageBlock2 instanceof TL_iv.pageBlockBlockquote) {
                nl9Var.setInputType(147457);
                nl9Var.setAllowNewlines(false);
                nl9Var.setSoftEnterNewline(false);
                nl9Var.setGravity(8388659);
                setPadding(pl.M(28.0f), pl.M(16.0f), pl.M(24.0f), pl.M(16.0f));
                nl9Var.setTextSize(1, Math.max(8, i - 2));
                nl9Var.setTypeface(null);
                nl9Var.setAccentHint(true);
            } else {
                if (!(pageBlock2 instanceof TL_iv.pageBlockPullquote)) {
                    nl9Var.setInputType(147457);
                    nl9Var.setAllowNewlines(false);
                    nl9Var.setSoftEnterNewline(false);
                    nl9Var.setGravity(8388659);
                    boolean z3 = pageBlock2 instanceof TL_iv.pageBlockHeading1;
                    boolean z4 = z3 || (pageBlock2 instanceof TL_iv.pageBlockHeading2) || (pageBlock2 instanceof TL_iv.pageBlockHeading3) || (pageBlock2 instanceof TL_iv.pageBlockHeading4) || (pageBlock2 instanceof TL_iv.pageBlockHeading5) || (pageBlock2 instanceof TL_iv.pageBlockHeading6);
                    f2 = 24.0f;
                    setPadding(pl.M(16.0f), pl.M(z4 ? 11.0f : 5.0f), pl.M(16.0f), pl.M(z4 ? 7.0f : 4.66f));
                    kl0 kl0Var3 = this.y;
                    if (kl0Var3 != null && kl0Var3.c > 0) {
                        int M = pl.M(16.0f);
                        rr9 rr9Var2 = this.E;
                        int b = rr9Var2 != null ? ((hn9) rr9Var2).b(this.y) : pl.M(8.0f);
                        int M2 = pl.M(16.0f);
                        rr9 rr9Var3 = this.E;
                        setPadding(M, b, M2, rr9Var3 != null ? ((hn9) rr9Var3).a(this.y) : pl.M(11.0f));
                    }
                    if (z3) {
                        nl9Var.setTextSize(1, i + 3);
                        nl9Var.setTypeface(pl.p1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockHeading2) {
                        nl9Var.setTextSize(1, i + 2);
                        nl9Var.setTypeface(pl.p1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockHeading3) {
                        nl9Var.setTextSize(1, i + 1);
                        nl9Var.setTypeface(pl.p1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockHeading4) {
                        nl9Var.setTextSize(1, i);
                        nl9Var.setTypeface(pl.p1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockHeading5) {
                        nl9Var.setTextSize(1, i - 1);
                        nl9Var.setTypeface(pl.p1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockHeading6) {
                        nl9Var.setTextSize(1, i - 2);
                        nl9Var.setTypeface(pl.p1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockFooter) {
                        nl9Var.setTextSize(1, i - 2);
                        nl9Var.setTypeface(null);
                        nl9Var.setTextColorKey(wtb.Pd);
                    } else {
                        nl9Var.setTextSize(1, (!(pageBlock2 instanceof TL_iv.pageBlockParagraph) || (kl0Var2 = this.y) == null || kl0Var2.k.isEmpty()) ? i : Math.max(8, i - 2));
                        nl9Var.setTypeface(null);
                    }
                    nl9Var.setAccentHint(false);
                    c = k4f.c(kl0Var);
                    int d = k4f.d(kl0Var);
                    if (c <= 0 || d > 0) {
                        z2 = kl0Var.b instanceof TL_iv.pageBlockPreformatted;
                        int paddingTop = getPaddingTop();
                        int paddingBottom = getPaddingBottom();
                        if (kl0Var.n) {
                            paddingTop = (kl0Var.l <= 0 ? 0 : pl.M(((r7 - 1) << 4) + 10)) + (z2 ? pl.M(f2) : 0);
                        }
                        if (kl0Var.o) {
                            paddingBottom = kl0Var.m <= 0 ? 0 : pl.M(((r8 - 1) << 4) + 10);
                        }
                        if (z2) {
                            c += pl.M(f);
                            d += pl.M(f);
                        }
                        if (qf6.a0) {
                            setPadding(getPaddingLeft() + c, paddingTop, getPaddingRight() + d, paddingBottom);
                        } else {
                            setPadding(getPaddingLeft() + d, paddingTop, getPaddingRight() + c, paddingBottom);
                        }
                    }
                    a(kl0Var);
                    J(kl0Var.b, false);
                    if (!String.valueOf(nl9Var.getText()).equals(y(kl0Var.b))) {
                        SpannableStringBuilder z5 = z(kl0Var.b);
                        if (xn9.F3(kl0Var.b)) {
                            SpannableString spannableString = new SpannableString(z5);
                            wr9.o(spannableString, 0, spannableString.length(), 1, false, null);
                            wr9.o(spannableString, 0, spannableString.length(), 2, false, null);
                            spannableStringBuilder = spannableString;
                        } else {
                            spannableStringBuilder = z5;
                        }
                        nl9Var.setTextSilently(tx3.n(spannableStringBuilder, nl9Var.getPaint().getFontMetricsInt(), false, null, 0, xn9.F3(kl0Var.b) ? 0.85f : 1.0f, 0));
                        D(nl9Var.getText());
                        nl9Var.f();
                        this.I = null;
                    }
                    D(nl9Var.getText());
                    K();
                    TL_iv.PageBlock pageBlock3 = kl0Var.b;
                    n = n(pageBlock3);
                    nl9 nl9Var2 = this.h;
                    if (n) {
                        nl9Var2.setVisibility(8);
                    } else {
                        g(pageBlock3);
                        nl9Var2.setTextSize(1, Math.max(8, mka.R0 - 2));
                        nl9Var2.setTypeface(pl.p1("fonts/rmedium.ttf"));
                        nl9Var2.setTextColorKey(wtb.Fi);
                        nl9Var2.setAccentHint(true);
                        nl9Var2.setHint(qf6.M0(2131754005, null));
                        if (pageBlock3 instanceof TL_iv.pageBlockPullquote) {
                            nl9Var2.setGravity(49);
                        } else {
                            nl9Var2.setGravity(8388659);
                        }
                        if (!String.valueOf(nl9Var2.getText()).equals(wr9.l(h(pageBlock3)))) {
                            nl9Var2.setTextSilently(tx3.m(wr9.r(h(pageBlock3), null, true), nl9Var2.getPaint().getFontMetricsInt(), false, null, 0));
                            nl9Var2.f();
                        }
                        G();
                    }
                    B();
                }
                nl9Var.setInputType(147457);
                nl9Var.setAllowNewlines(false);
                nl9Var.setSoftEnterNewline(true);
                nl9Var.setGravity(49);
                nl9Var.setCenterEmptyHint(true);
                setPadding(pl.M(40.0f), pl.M(16.0f), pl.M(40.0f), pl.M(16.0f));
                nl9Var.setTextSize(1, Math.max(8, i - 2));
                nl9Var.setTypeface(pl.p1("fonts/ritalic.ttf"));
                nl9Var.setAccentHint(true);
            }
        }
        f2 = 24.0f;
        c = k4f.c(kl0Var);
        int d2 = k4f.d(kl0Var);
        if (c <= 0) {
        }
        z2 = kl0Var.b instanceof TL_iv.pageBlockPreformatted;
        int paddingTop2 = getPaddingTop();
        int paddingBottom2 = getPaddingBottom();
        if (kl0Var.n) {
        }
        if (kl0Var.o) {
        }
        if (z2) {
        }
        if (qf6.a0) {
        }
        a(kl0Var);
        J(kl0Var.b, false);
        if (!String.valueOf(nl9Var.getText()).equals(y(kl0Var.b))) {
        }
        D(nl9Var.getText());
        K();
        TL_iv.PageBlock pageBlock32 = kl0Var.b;
        n = n(pageBlock32);
        nl9 nl9Var22 = this.h;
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
        nl9 nl9Var;
        float f;
        zrb textSelectionHelper;
        float f2;
        float f3;
        Canvas canvas3;
        float f4;
        int i;
        kl0 kl0Var = this.y;
        Paint paint = this.a0;
        LinearLayout linearLayout = this.b;
        stb stbVar = this.a;
        nl9 nl9Var2 = this.f;
        if (kl0Var != null) {
            TL_iv.PageBlock pageBlock = kl0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                paint.setColor(wtb.v0(wtb.ol, stbVar));
                int c = k4f.c(this.y);
                int d = k4f.d(this.y);
                int width = getWidth();
                if (c > 0 || d > 0) {
                    int M = pl.M(16.0f) + c;
                    int M2 = pl.M(16.0f) + d;
                    i = qf6.a0 ? M2 : M;
                    int width2 = getWidth();
                    if (!qf6.a0) {
                        M = M2;
                    }
                    width = width2 - M;
                } else {
                    i = 0;
                }
                float M3 = (i > 0 || width < getWidth()) ? pl.M(8.0f) : 0;
                nl9Var = nl9Var2;
                canvas2 = canvas;
                canvas2.drawRoundRect(i, pl.M(7.0f), width, getHeight() - pl.M(7.0f), M3, M3, paint);
            } else {
                nl9Var = nl9Var2;
                if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                    if (this.K == null) {
                        kg9 kg9Var = new kg9(this);
                        this.K = kg9Var;
                        kg9Var.a(null, null, null, this.a, 1);
                        k4f.a(this.K, stbVar);
                    }
                    RectF rectF = pl.P;
                    rectF.set(pl.M(16.0f), pl.M(8.0f), getWidth() - pl.M(16.0f), getHeight() - pl.M(8.0f));
                    float floor = (float) Math.floor(mka.T0 / 3.0f);
                    canvas3 = canvas;
                    this.K.c(floor, floor, floor, 1.0f, canvas3, rectF);
                    this.K.f(canvas3, rectF, 1.0f);
                } else {
                    canvas3 = canvas;
                    if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                        if (this.K == null) {
                            kg9 kg9Var2 = new kg9(this);
                            this.K = kg9Var2;
                            kg9Var2.a(null, null, null, this.a, 1);
                            k4f.a(this.K, stbVar);
                        }
                        if (this.L == null) {
                            Drawable mutate = getContext().getResources().getDrawable(R.drawable.mini_quote).mutate();
                            this.L = mutate;
                            mutate.setColorFilter(new PorterDuffColorFilter(wtb.v0(wtb.Fi, stbVar), PorterDuff.Mode.SRC_IN));
                        }
                        Layout layout = nl9Var.getLayout();
                        float width3 = getWidth();
                        if (layout != null && !TextUtils.isEmpty(layout.getText())) {
                            f4 = 0.0f;
                            for (int i2 = 0; i2 < layout.getLineCount(); i2++) {
                                width3 = Math.min(width3, layout.getLineLeft(i2) + nl9Var.getPaddingLeft() + nl9Var.getLeft() + linearLayout.getLeft());
                                f4 = Math.max(f4, layout.getLineRight(i2) + nl9Var.getPaddingLeft() + nl9Var.getLeft() + linearLayout.getLeft());
                            }
                        } else if (nl9Var.getHint() != null) {
                            float measureText = nl9Var.getPaint().measureText(nl9Var.getHint().toString());
                            width3 = Math.min(width3, ((getWidth() - measureText) / 2.0f) + pl.M(2.0f));
                            f4 = Math.max(0.0f, ((getWidth() + measureText) / 2.0f) + pl.M(2.0f));
                        } else {
                            f4 = 0.0f;
                        }
                        nl9 nl9Var3 = this.h;
                        if (nl9Var3.getVisibility() == 0) {
                            Layout layout2 = nl9Var3.getLayout();
                            if (layout2 != null && !TextUtils.isEmpty(layout2.getText())) {
                                for (int i3 = 0; i3 < layout2.getLineCount(); i3++) {
                                    width3 = Math.min(width3, layout2.getLineLeft(i3) + nl9Var3.getPaddingLeft() + nl9Var3.getLeft());
                                    f4 = Math.max(f4, layout2.getLineRight(i3) + nl9Var3.getPaddingLeft() + nl9Var3.getLeft());
                                }
                            } else if (nl9Var3.getHint() != null) {
                                float measureText2 = nl9Var3.getPaint().measureText(nl9Var3.getHint().toString());
                                width3 = Math.min(width3, ((getWidth() - measureText2) / 2.0f) + pl.M(2.0f));
                                f4 = Math.max(f4, ((getWidth() + measureText2) / 2.0f) + pl.M(2.0f));
                            }
                        }
                        if (width3 < f4) {
                            float M4 = width3 - pl.M(30.0f);
                            float M5 = pl.M(30.0f) + f4;
                            float floor2 = (float) Math.floor(mka.T0 / 2.0f);
                            int M6 = pl.M(8.0f);
                            int height = getHeight() - pl.M(8.0f);
                            RectF rectF2 = pl.P;
                            f = 2.0f;
                            rectF2.set(M4, M6, M5, height);
                            this.K.c(floor2, floor2, floor2, 1.0f, canvas3, rectF2);
                            canvas2 = canvas3;
                            canvas2.save();
                            int i4 = (int) M4;
                            this.L.setBounds(pl.M(8.0f) + i4, pl.M(7.0f) + M6, this.L.getIntrinsicWidth() + pl.M(8.0f) + i4, this.L.getIntrinsicHeight() + pl.M(7.0f) + M6);
                            canvas2.scale(-1.0f, -1.0f, this.L.getBounds().centerX(), this.L.getBounds().centerY());
                            this.L.draw(canvas2);
                            canvas2.restore();
                            canvas2.save();
                            int i5 = (int) M5;
                            this.L.setBounds((i5 - pl.M(8.0f)) - this.L.getIntrinsicWidth(), (height - pl.M(7.0f)) - this.L.getIntrinsicHeight(), i5 - pl.M(8.0f), height - pl.M(7.0f));
                            canvas2.scale(1.0f, -1.0f, this.L.getBounds().centerX(), this.L.getBounds().centerY());
                            this.L.draw(canvas2);
                            canvas2.restore();
                            if (this.W) {
                                float width4 = getWidth();
                                float height2 = getHeight();
                                Layout layout3 = nl9Var.getLayout();
                                if (layout3 != null) {
                                    f2 = 0.0f;
                                    f3 = 0.0f;
                                    for (int i6 = 0; i6 < layout3.getLineCount(); i6++) {
                                        height2 = Math.min(height2, layout3.getLineTop(i6) + nl9Var.getPaddingTop() + getPaddingTop());
                                        width4 = Math.min(width4, layout3.getLineLeft(i6) + nl9Var.getPaddingLeft() + nl9Var.getLeft() + linearLayout.getLeft());
                                        f2 = Math.max(f2, layout3.getLineRight(i6) + nl9Var.getPaddingLeft() + nl9Var.getLeft() + linearLayout.getLeft());
                                        f3 = Math.max(height2, layout3.getLineBottom(i6) + nl9Var.getPaddingTop() + getPaddingTop());
                                    }
                                } else {
                                    f2 = 0.0f;
                                    f3 = 0.0f;
                                }
                                if (width4 < f2 && height2 < f3) {
                                    float M7 = width4 - pl.M(4.0f);
                                    paint.setColor(wtb.p1(0.05f, wtb.v0(wtb.G6, stbVar)));
                                    canvas2.drawRoundRect(M7, height2 - pl.M(f), f2 + pl.M(4.0f), f3 + pl.M(f), pl.M(4.0f), pl.M(4.0f), paint);
                                }
                            }
                            rr9 rr9Var = this.E;
                            textSelectionHelper = rr9Var == null ? ((hn9) rr9Var).a.getTextSelectionHelper() : null;
                            if (textSelectionHelper != null) {
                                ArrayList arrayList = this.r;
                                arrayList.clear();
                                k(arrayList);
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    jsb jsbVar = (jsb) arrayList.get(i7);
                                    canvas2.save();
                                    canvas2.translate(jsbVar.getX(), jsbVar.getY());
                                    textSelectionHelper.Y(canvas2, this, i7);
                                    canvas2.restore();
                                }
                            }
                            super.dispatchDraw(canvas);
                            if (m()) {
                                return;
                            }
                            if (this.M == null) {
                                this.M = new se4(this);
                            }
                            TL_iv.pageBlockBlockquote pageblockblockquote = (TL_iv.pageBlockBlockquote) this.y.b;
                            int v0 = wtb.v0(wtb.Fi, stbVar);
                            int M8 = pl.M(3.333f);
                            this.M.c(canvas2, this.N, x07.x(16.0f, getWidth(), M8), x07.x(8.0f, getHeight(), M8), v0, pageblockblockquote.collapsed, i());
                            return;
                        }
                    }
                }
                canvas2 = canvas3;
            }
        } else {
            canvas2 = canvas;
            nl9Var = nl9Var2;
        }
        f = 2.0f;
        if (this.W) {
        }
        rr9 rr9Var2 = this.E;
        if (rr9Var2 == null) {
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
                        rr9 rr9Var = this.E;
                        if (rr9Var != null) {
                            xn9 xn9Var = ((hn9) rr9Var).a;
                            lm9 lm9Var = xn9Var.R3;
                            if (lm9Var != null) {
                                lm9Var.g();
                            }
                            xn9Var.p3.onContentChanged();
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
            nl9 nl9Var = this.h;
            if (nl9Var.getVisibility() == 0 && (layout = nl9Var.getLayout()) != null && layout.getLineCount() > 0) {
                if (this.M == null) {
                    this.M = new se4(this);
                }
                int lineCount = layout.getLineCount() - 1;
                int measuredHeight = this.b.getMeasuredHeight() + getPaddingTop();
                float lineRight = layout.getLineRight(lineCount) + nl9Var.getPaddingLeft() + getPaddingLeft();
                float lineTop = layout.getLineTop(lineCount) + nl9Var.getPaddingTop() + measuredHeight;
                float lineBottom = layout.getLineBottom(lineCount) + nl9Var.getPaddingTop() + measuredHeight;
                int M = pl.M(3.333f);
                float x = x07.x(16.0f, i, M);
                this.M.getClass();
                float M2 = x - ((pl.M(23.66f) + r6.a) + (pl.M(3.333f) << 1));
                this.M.getClass();
                int i3 = i2 - M;
                float M3 = i3 - pl.M(17.66f);
                float f = i3;
                boolean z = lineRight > M2;
                boolean z2 = lineBottom > M3 && lineTop < f;
                if (z && z2) {
                    return (int) Math.ceil(Math.max(0.0f, (((lineBottom + pl.M(4.0f)) + r9) + M) - i2));
                }
            }
        }
        return 0;
    }

    public final void f() {
        kl0 kl0Var = this.y;
        if (kl0Var != null) {
            g(kl0Var.b);
        }
        nl9 nl9Var = this.h;
        if (nl9Var.getVisibility() != 0) {
            nl9Var.setVisibility(0);
            requestLayout();
        }
        nl9Var.P();
        nl9Var.setSelection(nl9Var.length());
    }

    public nl9 getAuthorEditText() {
        return this.h;
    }

    public nl9 getEditText() {
        return this.f;
    }

    public kl0 getRow() {
        return this.y;
    }

    public ep4 getStyleDelegate() {
        return this.f;
    }

    public final boolean i() {
        Layout layout;
        return m() && (layout = this.f.getLayout()) != null && layout.getLineCount() > 3;
    }

    @Override // yrb
    public final void k(ArrayList arrayList) {
        Layout layout;
        nl9 nl9Var = this.f;
        Layout layout2 = nl9Var.getLayout();
        if (layout2 != null) {
            LinearLayout linearLayout = this.b;
            arrayList.add(new wq9(layout2, nl9Var.getPaddingLeft() + nl9Var.getLeft() + linearLayout.getLeft(), nl9Var.getPaddingTop() + nl9Var.getTop() + linearLayout.getTop(), (byte) 1));
        }
        nl9 nl9Var2 = this.h;
        if (nl9Var2.getVisibility() != 0 || (layout = nl9Var2.getLayout()) == null) {
            return;
        }
        arrayList.add(new wq9(layout, nl9Var2.getPaddingLeft() + nl9Var2.getLeft(), nl9Var2.getPaddingTop() + nl9Var2.getTop(), (byte) 2));
    }

    public final boolean l() {
        return this.h.getVisibility() == 0;
    }

    public final boolean m() {
        kl0 kl0Var = this.y;
        return kl0Var != null && (kl0Var.b instanceof TL_iv.pageBlockBlockquote);
    }

    public final void o(boolean z) {
        rr9 rr9Var;
        this.f.setHint(getHint());
        if (z || (rr9Var = this.E) == null) {
            return;
        }
        ((hn9) rr9Var).a.p3.b(this, null);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        H();
        nl9 nl9Var = this.h;
        if (nl9Var.getVisibility() == 8) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        LinearLayout linearLayout = this.b;
        linearLayout.layout(paddingLeft, paddingTop, linearLayout.getMeasuredWidth() + paddingLeft, linearLayout.getMeasuredHeight() + paddingTop);
        int measuredHeight = linearLayout.getMeasuredHeight() + paddingTop;
        nl9Var.layout(paddingLeft, measuredHeight, nl9Var.getMeasuredWidth() + paddingLeft, nl9Var.getMeasuredHeight() + measuredHeight);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        F();
        int size = View.MeasureSpec.getSize(i);
        nl9 nl9Var = this.h;
        if (nl9Var.getVisibility() == 8) {
            this.P = 0;
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
            return;
        }
        int max = Math.max(0, (size - getPaddingLeft()) - getPaddingRight());
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30);
        LinearLayout linearLayout = this.b;
        linearLayout.measure(makeMeasureSpec, 0);
        nl9Var.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30), 0);
        int paddingBottom = getPaddingBottom() + nl9Var.getMeasuredHeight() + linearLayout.getMeasuredHeight() + getPaddingTop();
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

    @Override // ptb
    public final void updateColors() {
        try {
            I();
            if (getBackground() instanceof em9) {
                ((em9) getBackground()).a(wtb.v0(wtb.d6, this.a));
                invalidate();
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public final void v() {
        kl0 kl0Var = this.y;
        if (kl0Var == null || !n(kl0Var.b)) {
            return;
        }
        TL_iv.PageBlock pageBlock = this.y.b;
        TL_iv.RichText f = wr9.f(this.h.getText());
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
        se4 se4Var = this.M;
        if (se4Var != null) {
            return drawable == ((un) se4Var.e) || drawable == ((y69) se4Var.f);
        }
        return false;
    }

    public final void w() {
        kl0 kl0Var = this.y;
        if (kl0Var != null) {
            b(kl0Var.b, this.f.getText());
        }
    }
}
