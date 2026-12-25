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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class v2a extends FrameLayout implements w6c, e5c {
    public s2a H;
    public boolean I;
    public boolean J;
    public rx9 K;
    public String L;
    public int M;
    public sr9 N;
    public Drawable O;
    public ok4 P;
    public final RectF Q;
    public boolean R;
    public int S;
    public um T;
    public int U;
    public int V;
    public boolean W;
    public final z6c a;
    public Drawable a0;
    public final LinearLayout b;
    public int b0;
    public final View c;
    public boolean c0;
    public final w8 d;
    public final Paint d0;
    public final a79 e;
    public final pw9 f;
    public final pw9 h;
    public boolean n;
    public final ArrayList r;
    public LinearLayout s;
    public TextView w;
    public ImageView x;
    public mn0 y;

    public v2a(Context context, z6c z6cVar) {
        super(context);
        this.r = new ArrayList();
        this.Q = new RectF();
        this.U = -1;
        this.V = -1;
        final byte b = 1;
        this.d0 = new Paint(1);
        this.a = z6cVar;
        setPadding(cn.M(16.0f), cn.M(5.0f), cn.M(16.0f), cn.M(4.66f));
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
        w8Var.setPaddingRelative(cn.M(6.0f), 0, 0, 0);
        w8Var.setSingleLine(true);
        w8Var.setIncludeFontPadding(false);
        w8Var.setTextSize(1, 16.0f);
        linearLayout.addView(w8Var, eff.o(18, -2));
        a79 a79Var = new a79(context, z6cVar);
        this.e = a79Var;
        a79Var.setVisibility(8);
        a79Var.setOnClickListener(new n2a(this, b2));
        linearLayout.addView(a79Var, eff.o(18, -2));
        pw9 pw9Var = new pw9(context, z6cVar);
        this.f = pw9Var;
        pw9Var.setPadding(cn.M(2.0f), 0, cn.M(2.0f), 0);
        pw9Var.setListener(new q2a(this));
        pw9Var.setDelegate(new p04(this) { // from class: o2a
            public final /* synthetic */ v2a b;

            {
                this.b = this;
            }

            @Override // p04
            public final void u() {
                byte b3 = b2;
                v2a v2aVar = this.b;
                switch (b3) {
                    case 0:
                        if (!v2aVar.W && v2aVar.y != null) {
                            v2aVar.K();
                            v2a.b(v2aVar.y.b, v2aVar.f.getText());
                            s2a s2aVar = v2aVar.H;
                            if (s2aVar != null) {
                                ((jy9) s2aVar).a.f4();
                                break;
                            }
                        }
                        break;
                    default:
                        if (v2aVar.y != null) {
                            v2aVar.v();
                            s2a s2aVar2 = v2aVar.H;
                            if (s2aVar2 != null) {
                                ((jy9) s2aVar2).a.f4();
                                break;
                            }
                        }
                        break;
                }
            }
        });
        pw9Var.setOnFocusChangeListener(new pv0(this, (byte) 17));
        linearLayout.addView(pw9Var, eff.l(1.0f, 0, -2));
        addView(linearLayout, eff.e(-1, -2, 51));
        pw9 pw9Var2 = new pw9(context, z6cVar);
        this.h = pw9Var2;
        pw9Var2.setPadding(cn.M(2.0f), cn.M(2.0f), cn.M(2.0f), cn.M(1.0f));
        pw9Var2.setAllowNewlines(false);
        pw9Var2.setInputType(147457);
        pw9Var2.setListener(new r2a(this));
        pw9Var2.setDelegate(new p04(this) { // from class: o2a
            public final /* synthetic */ v2a b;

            {
                this.b = this;
            }

            @Override // p04
            public final void u() {
                byte b3 = b;
                v2a v2aVar = this.b;
                switch (b3) {
                    case 0:
                        if (!v2aVar.W && v2aVar.y != null) {
                            v2aVar.K();
                            v2a.b(v2aVar.y.b, v2aVar.f.getText());
                            s2a s2aVar = v2aVar.H;
                            if (s2aVar != null) {
                                ((jy9) s2aVar).a.f4();
                                break;
                            }
                        }
                        break;
                    default:
                        if (v2aVar.y != null) {
                            v2aVar.v();
                            s2a s2aVar2 = v2aVar.H;
                            if (s2aVar2 != null) {
                                ((jy9) s2aVar2).a.f4();
                                break;
                            }
                        }
                        break;
                }
            }
        });
        pw9Var2.setVisibility(8);
        addView(pw9Var2, eff.e(-1, -2, 51));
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
        pageBlock.text = x2a.f(charSequence);
    }

    public static void c(TL_iv.PageBlock pageBlock, String str) {
        TL_iv.textPlain textplain = new TL_iv.textPlain();
        textplain.text = str;
        pageBlock.text = textplain;
    }

    private String getHint() {
        mn0 mn0Var = this.y;
        if (mn0Var != null) {
            TL_iv.PageBlock pageBlock = mn0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockHeading1) {
                return uo6.M0(mn0Var.p ? 2131753967 : 2131753983, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockHeading2) {
                return uo6.M0(2131753982, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockHeading3) {
                return uo6.M0(2131753981, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockHeading4) {
                return uo6.M0(2131753980, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockHeading5) {
                return uo6.M0(2131753979, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockHeading6) {
                return uo6.M0(2131753978, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                return uo6.M0(2131753972, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                return uo6.M0(2131753969, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                return uo6.M0(2131753969, null);
            }
            if (mn0Var.q) {
                return uo6.M0(2131753968, null);
            }
        }
        return null;
    }

    public static void h(TL_iv.PageBlock pageBlock) {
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

    public static TL_iv.RichText i(TL_iv.PageBlock pageBlock) {
        if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
            return ((TL_iv.pageBlockBlockquote) pageBlock).caption;
        }
        if (pageBlock instanceof TL_iv.pageBlockPullquote) {
            return ((TL_iv.pageBlockPullquote) pageBlock).caption;
        }
        return null;
    }

    public static boolean k(pw9 pw9Var, int i, int i2, int i3, int i4) {
        return pw9Var.length() == 0 && i3 >= i && i3 <= pw9Var.getWidth() + i && i4 >= i2 && i4 <= pw9Var.getHeight() + i2;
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

    public static u2a q(mn0 mn0Var, String str) {
        int i;
        int i2;
        char charAt;
        char charAt2;
        if (str == null || mn0Var == null) {
            return null;
        }
        String trim = str.trim();
        int i3 = 2;
        if (trim.length() == 3 && (((charAt2 = trim.charAt(0)) == '-' || charAt2 == '*' || charAt2 == '_') && trim.charAt(1) == charAt2 && trim.charAt(2) == charAt2)) {
            return new u2a(new TL_iv.pageBlockDivider(), 0, 0);
        }
        String lowerCase = trim.toLowerCase();
        if (lowerCase.length() == 3 && lowerCase.charAt(0) == '/' && lowerCase.charAt(1) == 'h' && (charAt = lowerCase.charAt(2)) >= '1' && charAt <= '6') {
            return new u2a(u(charAt - '0'), mn0Var.c, mn0Var.d);
        }
        if (lowerCase.equals("/code") || lowerCase.equals("/pre") || lowerCase.equals("/preformatted")) {
            return new u2a(new TL_iv.pageBlockPreformatted(), 0, 0);
        }
        if (lowerCase.equals("/footer")) {
            return new u2a(new TL_iv.pageBlockFooter(), 0, 0);
        }
        if (lowerCase.equals("/quote") || lowerCase.equals("/blockquote")) {
            TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
            pageblockblockquote.caption = new TL_iv.textEmpty();
            return new u2a(pageblockblockquote, 0, 0);
        }
        if (lowerCase.equals("/pullquote")) {
            TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
            pageblockpullquote.caption = new TL_iv.textEmpty();
            return new u2a(pageblockpullquote, 0, 0);
        }
        if (!lowerCase.equals("/table") && !lowerCase.startsWith("/table ")) {
            return null;
        }
        if (lowerCase.length() > 7) {
            String trim2 = lowerCase.substring(7).trim();
            int indexOf = trim2.indexOf(v28.E1);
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
                return new u2a(t(i3, i), 0, 0);
            }
        }
        i = 2;
        return new u2a(t(i3, i), 0, 0);
    }

    public static u2a r(mn0 mn0Var, String str) {
        int length;
        char charAt;
        if (mn0Var == null || str == null || (length = str.length()) < 2) {
            return null;
        }
        int i = length - 1;
        if (str.charAt(i) != ' ') {
            return null;
        }
        TL_iv.PageBlock pageBlock = mn0Var.b;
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
            return new u2a(u(i2), mn0Var.c, mn0Var.d);
        }
        if (!z) {
            return null;
        }
        if (mn0Var.c == 0 && length == 2) {
            char charAt2 = str.charAt(0);
            if (charAt2 == '-' || charAt2 == '*' || charAt2 == '+') {
                TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                c(pageblockparagraph, "");
                return new u2a(pageblockparagraph, 1, 0);
            }
            if (charAt2 == '|') {
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                return new u2a(pageblockblockquote, 0, 0);
            }
        }
        if (mn0Var.c == 0 && length == 3 && str.charAt(0) == '[' && str.charAt(1) == ']') {
            return s(false);
        }
        if (mn0Var.c == 0 && length == 4 && str.charAt(0) == '[' && str.charAt(2) == ']') {
            char charAt3 = str.charAt(1);
            if (charAt3 == ' ') {
                return s(false);
            }
            if (charAt3 == 'x' || charAt3 == 'X') {
                return s(true);
            }
        }
        if (mn0Var.c == 0 && length == 3 && Character.isDigit(str.charAt(0)) && ((charAt = str.charAt(1)) == '.' || charAt == ')')) {
            TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
            c(pageblockparagraph2, "");
            return new u2a(pageblockparagraph2, 1, 1);
        }
        if (mn0Var.c != 0 || length != 4) {
            return null;
        }
        char charAt4 = str.charAt(0);
        if ((charAt4 == '-' || charAt4 == '*' || charAt4 == '_') && str.charAt(1) == charAt4 && str.charAt(2) == charAt4) {
            return new u2a(new TL_iv.pageBlockDivider(), 0, 0);
        }
        if (charAt4 == '`' && str.charAt(1) == '`' && str.charAt(2) == '`') {
            return new u2a(new TL_iv.pageBlockPreformatted(), 0, 0);
        }
        return null;
    }

    public static u2a s(boolean z) {
        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
        c(pageblockparagraph, "");
        return new u2a(pageblockparagraph, 1, 0, true, z);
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
                pagetablerow.cells.add(f2c.f());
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

    public static boolean x(pw9 pw9Var, int i, int i2, int i3, int i4) {
        int lineForVertical;
        Layout layout = pw9Var.getLayout();
        if (layout != null && pw9Var.length() != 0) {
            int paddingLeft = i3 - (pw9Var.getPaddingLeft() + i);
            int paddingTop = i4 - (pw9Var.getPaddingTop() + i2);
            if (paddingTop >= 0 && paddingTop < layout.getHeight() && (lineForVertical = layout.getLineForVertical(paddingTop)) >= 0 && lineForVertical < layout.getLineCount()) {
                int M = cn.M(24.0f);
                int max = Math.max(0, (pw9Var.getWidth() - pw9Var.getPaddingLeft()) - pw9Var.getPaddingRight());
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
        return x2a.l(pageBlock.text);
    }

    public static SpannableStringBuilder z(TL_iv.PageBlock pageBlock) {
        if (pageBlock == null) {
            return null;
        }
        return x2a.r(pageBlock.text, pageBlock, true);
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
        mn0 mn0Var = this.y;
        byte b = 1;
        if (mn0Var != null) {
            TL_iv.PageBlock pageBlock = mn0Var.b;
            if ((pageBlock instanceof TL_iv.pageBlockPreformatted) && !TextUtils.isEmpty(((TL_iv.pageBlockPreformatted) pageBlock).language)) {
                rx9 rx9Var = new rx9(this, b);
                this.K = rx9Var;
                postDelayed(rx9Var, 100L);
                return;
            }
        }
        this.M++;
        Editable text = this.f.getText();
        if (text != null) {
            for (to2 to2Var : (to2[]) text.getSpans(0, text.length(), to2.class)) {
                text.removeSpan(to2Var);
            }
        }
        this.L = null;
    }

    public final void C(xv9 xv9Var) {
        if (this.H == null || this.y == null || xv9Var == null) {
            return;
        }
        List<String> list = xv9Var.c;
        if (list.isEmpty()) {
            return;
        }
        for (String str : list) {
            int p = p(str);
            if (p != 0) {
                ((jy9) this.H).c(this.y, p);
                return;
            }
            u2a q = q(this.y, str);
            if (q == null) {
                q = r(this.y, pl4.q(str, " "));
            }
            if (q != null) {
                ((jy9) this.H).d(this.y, q.a, q.b, q.c, q.d, q.e);
                return;
            }
        }
    }

    public final void D(Editable editable) {
        mn0 mn0Var = this.y;
        if (mn0Var != null && az9.H3(mn0Var.b) && k09.B(editable)) {
            pw9 pw9Var = this.f;
            Paint.FontMetricsInt fontMetricsInt = pw9Var.getPaint().getFontMetricsInt();
            int max = Math.max(1, Math.round((pw9Var.getTextSize() * 0.85f) / 1.2f));
            for (p24 p24Var : (p24[]) editable.getSpans(0, editable.length(), p24.class)) {
                p24Var.b = 0.85f;
            }
            for (co coVar : (co[]) editable.getSpans(0, editable.length(), co.class)) {
                coVar.replaceFontMetrics(fontMetricsInt);
                coVar.setSize(max);
            }
        }
    }

    public final void F() {
        s2a s2aVar;
        mn0 mn0Var = this.y;
        if (mn0Var == null || mn0Var.c <= 0 || (s2aVar = this.H) == null) {
            return;
        }
        int b = ((jy9) s2aVar).b(mn0Var);
        int a = ((jy9) this.H).a(this.y);
        mn0 mn0Var2 = this.y;
        if (mn0Var2.n) {
            b = mn0Var2.l <= 0 ? 0 : cn.M(((r0 - 1) << 4) + 10);
        }
        mn0 mn0Var3 = this.y;
        if (mn0Var3.o) {
            a = mn0Var3.m <= 0 ? 0 : cn.M(((r1 - 1) << 4) + 10);
        }
        if (b == getPaddingTop() && a == getPaddingBottom()) {
            return;
        }
        setPadding(getPaddingLeft(), b, getPaddingRight(), a);
    }

    public final void G() {
        mn0 mn0Var = this.y;
        pw9 pw9Var = this.f;
        pw9 pw9Var2 = this.h;
        if (mn0Var != null && n(mn0Var.b) && (pw9Var.length() > 0 || pw9Var2.length() > 0)) {
            if (pw9Var2.getVisibility() != 0) {
                pw9Var2.setVisibility(0);
                requestLayout();
                return;
            }
            return;
        }
        if (pw9Var2.getVisibility() != 8) {
            if (pw9Var2.isFocused()) {
                pw9Var.requestFocus();
            }
            pw9Var2.setVisibility(8);
            requestLayout();
        }
    }

    public final void H() {
        int i;
        Layout layout;
        int lineStart;
        pw9 pw9Var = this.f;
        if (pw9Var.getText() != null) {
            Editable text = pw9Var.getText();
            int i2 = -1;
            if (!m() || !((TL_iv.pageBlockBlockquote) this.y.b).collapsed || (layout = pw9Var.getLayout()) == null || layout.getLineCount() <= 3 || (lineStart = layout.getLineStart(3)) >= (i = text.length())) {
                i = -1;
            } else {
                i2 = lineStart;
            }
            if (i2 == this.U && i == this.V) {
                return;
            }
            this.W = true;
            try {
                um umVar = this.T;
                if (umVar != null) {
                    text.removeSpan(umVar);
                }
                if (i2 >= 0) {
                    um umVar2 = this.T;
                    if (umVar2 == null) {
                        umVar2 = new um(this, (byte) 2);
                        this.T = umVar2;
                    }
                    text.setSpan(umVar2, i2, i, 33);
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
        pw9 pw9Var = this.h;
        if (pw9Var != null) {
            pw9Var.updateColors();
        }
        int i = d7c.A6;
        z6c z6cVar = this.a;
        this.d.setTextColor(d7c.u0(i, z6cVar));
        if (this.O != null) {
            int u0 = d7c.u0(d7c.xi, z6cVar);
            Drawable drawable = this.O;
            if (drawable != this.a0 || u0 != this.b0) {
                this.a0 = drawable;
                this.b0 = u0;
                drawable.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            }
        }
        sr9 sr9Var = this.N;
        if (sr9Var != null) {
            clf.a(sr9Var, z6cVar);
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
            cn.F2(linearLayout);
            this.s = null;
        }
        if (this.s == null) {
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            this.s = linearLayout2;
            linearLayout2.setOrientation(0);
            LinearLayout linearLayout3 = this.s;
            int i = d7c.c6;
            f8c.R(linearLayout3, d7c.W(d7c.u0(i, this.a), cn.M(3.0f), cn.M(3.0f)), null, f8c.M(i), this.a);
            this.s.setPadding(cn.M(6.0f), cn.M(2.0f), cn.M(2.0f), cn.M(2.0f));
            addView(this.s, eff.d(-2, -2.0f, 53, 0.0f, -15.0f, -5.0f, 0.0f));
            TextView textView = new TextView(getContext());
            this.w = textView;
            byte b = 1;
            textView.setTextSize(1, 12.0f);
            this.w.setGravity(17);
            this.s.addView(this.w, eff.t(-2, -2, 16, 0, 0, 0, 0));
            ImageView imageView = new ImageView(getContext());
            this.x = imageView;
            imageView.setImageResource(R.drawable.arrows_select);
            this.s.addView(this.x, eff.s(16, 16, 16, 0.0f, 0.66f, 0.0f, 0.0f));
            c39 c39Var = ap2.a;
            synchronized (c39Var.a) {
                if (!c39Var.f) {
                    c39Var.b.execute(new x29(c39Var, (byte) 1));
                }
            }
            this.s.setOnClickListener(new n2a(this, b));
            this.s.setOnLongClickListener(new p2a());
        }
        String str = ((TL_iv.pageBlockPreformatted) pageBlock).language;
        int i2 = d7c.A6;
        d7c.q1(TextUtils.isEmpty(str) ? 0.5f : 0.75f, d7c.u0(i2, this.a));
        b8c K = f8c.K(TextUtils.isEmpty(str) ? 0.5f : 0.75f, i2);
        ImageView imageView2 = this.x;
        z6c z6cVar = this.a;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        int i3 = K.a;
        float f = K.d;
        int P = f8c.P(i3, -1, 2, f, z6cVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView2.setColorFilter(porterDuffColorFilter);
        f8c.N(imageView2, 5, i3, -1, 2, f, z6cVar, P, porterDuffColorFilter).h = mode;
        f8c.Y(this.w, K, this.a);
        boolean isEmpty = TextUtils.isEmpty(str);
        TextView textView2 = this.w;
        if (isEmpty) {
            textView2.setText(uo6.M0(2131753970, null));
        } else {
            textView2.setText(nh7.b(str));
        }
        this.s.setVisibility(0);
    }

    public final void K() {
        mn0 mn0Var = this.y;
        boolean z = false;
        if (mn0Var != null && mn0Var.d > 0) {
            pw9 pw9Var = this.f;
            if (pw9Var.length() > 0 && (pw9Var.c(0, 1) & 1) != 0) {
                z = true;
            }
        }
        this.d.setTypeface(z ? cn.o() : null);
        mn0 mn0Var2 = this.y;
        if (mn0Var2 == null || mn0Var2.d <= 0) {
            return;
        }
        a(mn0Var2);
    }

    public final void a(mn0 mn0Var) {
        int d;
        int i;
        mn0 mn0Var2;
        int i2;
        int i3 = mn0Var.c;
        a79 a79Var = this.e;
        w8 w8Var = this.d;
        View view = this.c;
        if (i3 <= 0) {
            view.setVisibility(8);
            w8Var.setVisibility(8);
            a79Var.setVisibility(8);
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        layoutParams.width = cn.M(24.0f) * (i3 - 1);
        view.setLayoutParams(layoutParams);
        view.setVisibility(i3 > 1 ? 0 : 8);
        if (mn0Var.e) {
            w8Var.setVisibility(8);
            a79Var.setVisibility(0);
            ((CheckBoxBase) a79Var.b).f(-1, mn0Var.f, false);
            return;
        }
        a79Var.setVisibility(8);
        w8Var.setVisibility(0);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) w8Var.getLayoutParams();
        if (mn0Var.d == 0) {
            d = cn.M(18.0f);
        } else {
            s2a s2aVar = this.H;
            if (s2aVar != null) {
                TextPaint paint = w8Var.getPaint();
                ArrayList arrayList = ((jy9) s2aVar).a.w3;
                int indexOf = arrayList.indexOf(mn0Var);
                if (indexOf < 0 || (i = mn0Var.c) <= 0 || mn0Var.d <= 0) {
                    d = jz6.d(10.0f, (int) Math.ceil(paint.measureText(bxb.j(new StringBuilder(), mn0Var.d, "."))), cn.M(28.0f));
                } else {
                    int i4 = indexOf;
                    while (i4 > 0) {
                        mn0 mn0Var3 = (mn0) arrayList.get(i4 - 1);
                        int i5 = mn0Var3.c;
                        if (i5 < i || (i5 == i && mn0Var3.d <= 0)) {
                            break;
                        } else {
                            i4--;
                        }
                    }
                    int i6 = indexOf + 1;
                    while (i6 < arrayList.size() && (i2 = (mn0Var2 = (mn0) arrayList.get(i6)).c) >= i && (i2 != i || mn0Var2.d > 0)) {
                        i6++;
                    }
                    Paint paint2 = new Paint(paint);
                    paint2.setTypeface(cn.o());
                    float f = 0.0f;
                    while (i4 < i6) {
                        mn0 mn0Var4 = (mn0) arrayList.get(i4);
                        if (mn0Var4.c == i && mn0Var4.d > 0) {
                            f = Math.max(f, paint2.measureText(mn0Var4.d + "."));
                        }
                        i4++;
                    }
                    d = jz6.d(10.0f, (int) Math.ceil(f), cn.M(28.0f));
                }
            } else {
                int M = cn.M(28.0f);
                TextPaint paint3 = w8Var.getPaint();
                d = jz6.d(10.0f, (int) Math.ceil(paint3.measureText(mn0Var.d + ".")), M);
            }
        }
        if (layoutParams2.width != d) {
            layoutParams2.width = d;
            w8Var.setLayoutParams(layoutParams2);
        }
        w8Var.setText(mn0Var.d == 0 ? "" : bxb.j(new StringBuilder(), mn0Var.d, "."));
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.xi));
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
    public final void d(mn0 mn0Var, s2a s2aVar, boolean z) {
        float f;
        float f2;
        mn0 mn0Var2;
        int c;
        boolean z2;
        boolean n;
        SpannableStringBuilder spannableStringBuilder;
        this.y = mn0Var;
        this.H = s2aVar;
        this.I = z;
        this.V = -1;
        this.U = -1;
        TL_iv.PageBlock pageBlock = mn0Var.b;
        pw9 pw9Var = this.f;
        pw9Var.setBlock(pageBlock);
        TL_iv.PageBlock pageBlock2 = mn0Var.b;
        int i = xwa.S0;
        pw9Var.setCenterEmptyHint(false);
        pw9Var.setHint(getHint());
        pw9Var.setTextColorKey(d7c.A6);
        pw9Var.setLineSpacing(0.0f, 1.0f);
        if (pageBlock2 instanceof TL_iv.pageBlockPreformatted) {
            f = 8.0f;
            setPadding(cn.M(16.0f), cn.M(31.0f), cn.M(16.0f), cn.M(19.0f));
            pw9Var.setInputType(655505);
            pw9Var.setAllowNewlines(true);
            pw9Var.setSoftEnterNewline(false);
            pw9Var.setGravity(8388659);
            pw9Var.setTextSize(1, i - 1);
            pw9Var.setTypeface(Typeface.MONOSPACE);
            pw9Var.setLineSpacing(pw9Var.getPaint().getFontSpacing() * 0.3f, 1.0f);
            pw9Var.setAccentHint(false);
        } else {
            f = 8.0f;
            if (pageBlock2 instanceof TL_iv.pageBlockBlockquote) {
                pw9Var.setInputType(147457);
                pw9Var.setAllowNewlines(false);
                pw9Var.setSoftEnterNewline(false);
                pw9Var.setGravity(8388659);
                setPadding(cn.M(28.0f), cn.M(16.0f), cn.M(24.0f), cn.M(16.0f));
                pw9Var.setTextSize(1, Math.max(8, i - 2));
                pw9Var.setTypeface(null);
                pw9Var.setAccentHint(true);
            } else {
                if (!(pageBlock2 instanceof TL_iv.pageBlockPullquote)) {
                    pw9Var.setInputType(147457);
                    pw9Var.setAllowNewlines(false);
                    pw9Var.setSoftEnterNewline(false);
                    pw9Var.setGravity(8388659);
                    boolean z3 = pageBlock2 instanceof TL_iv.pageBlockHeading1;
                    boolean z4 = z3 || (pageBlock2 instanceof TL_iv.pageBlockHeading2) || (pageBlock2 instanceof TL_iv.pageBlockHeading3) || (pageBlock2 instanceof TL_iv.pageBlockHeading4) || (pageBlock2 instanceof TL_iv.pageBlockHeading5) || (pageBlock2 instanceof TL_iv.pageBlockHeading6);
                    f2 = 24.0f;
                    setPadding(cn.M(16.0f), cn.M(z4 ? 11.0f : 5.0f), cn.M(16.0f), cn.M(z4 ? 7.0f : 4.66f));
                    mn0 mn0Var3 = this.y;
                    if (mn0Var3 != null && mn0Var3.c > 0) {
                        int M = cn.M(16.0f);
                        s2a s2aVar2 = this.H;
                        int b = s2aVar2 != null ? ((jy9) s2aVar2).b(this.y) : cn.M(8.0f);
                        int M2 = cn.M(16.0f);
                        s2a s2aVar3 = this.H;
                        setPadding(M, b, M2, s2aVar3 != null ? ((jy9) s2aVar3).a(this.y) : cn.M(11.0f));
                    }
                    if (z3) {
                        pw9Var.setTextSize(1, i + 3);
                        pw9Var.setTypeface(cn.r1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockHeading2) {
                        pw9Var.setTextSize(1, i + 2);
                        pw9Var.setTypeface(cn.r1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockHeading3) {
                        pw9Var.setTextSize(1, i + 1);
                        pw9Var.setTypeface(cn.r1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockHeading4) {
                        pw9Var.setTextSize(1, i);
                        pw9Var.setTypeface(cn.r1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockHeading5) {
                        pw9Var.setTextSize(1, i - 1);
                        pw9Var.setTypeface(cn.r1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockHeading6) {
                        pw9Var.setTextSize(1, i - 2);
                        pw9Var.setTypeface(cn.r1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockFooter) {
                        pw9Var.setTextSize(1, i - 2);
                        pw9Var.setTypeface(null);
                        pw9Var.setTextColorKey(d7c.Jd);
                    } else {
                        pw9Var.setTextSize(1, (!(pageBlock2 instanceof TL_iv.pageBlockParagraph) || (mn0Var2 = this.y) == null || mn0Var2.k.isEmpty()) ? i : Math.max(8, i - 2));
                        pw9Var.setTypeface(null);
                    }
                    pw9Var.setAccentHint(false);
                    c = clf.c(mn0Var);
                    int d = clf.d(mn0Var);
                    if (c <= 0 || d > 0) {
                        z2 = mn0Var.b instanceof TL_iv.pageBlockPreformatted;
                        int paddingTop = getPaddingTop();
                        int paddingBottom = getPaddingBottom();
                        if (mn0Var.n) {
                            paddingTop = (mn0Var.l <= 0 ? 0 : cn.M(((r7 - 1) << 4) + 10)) + (z2 ? cn.M(f2) : 0);
                        }
                        if (mn0Var.o) {
                            paddingBottom = mn0Var.m <= 0 ? 0 : cn.M(((r8 - 1) << 4) + 10);
                        }
                        if (z2) {
                            c += cn.M(f);
                            d += cn.M(f);
                        }
                        if (uo6.a0) {
                            setPadding(getPaddingLeft() + c, paddingTop, getPaddingRight() + d, paddingBottom);
                        } else {
                            setPadding(getPaddingLeft() + d, paddingTop, getPaddingRight() + c, paddingBottom);
                        }
                    }
                    a(mn0Var);
                    J(mn0Var.b, false);
                    if (!String.valueOf(pw9Var.getText()).equals(y(mn0Var.b))) {
                        SpannableStringBuilder z5 = z(mn0Var.b);
                        if (az9.H3(mn0Var.b)) {
                            SpannableString spannableString = new SpannableString(z5);
                            x2a.o(spannableString, 0, spannableString.length(), 1, false, null);
                            x2a.o(spannableString, 0, spannableString.length(), 2, false, null);
                            spannableStringBuilder = spannableString;
                        } else {
                            spannableStringBuilder = z5;
                        }
                        pw9Var.setTextSilently(s24.n(spannableStringBuilder, pw9Var.getPaint().getFontMetricsInt(), false, null, 0, az9.H3(mn0Var.b) ? 0.85f : 1.0f, 0));
                        D(pw9Var.getText());
                        pw9Var.f();
                        this.L = null;
                    }
                    D(pw9Var.getText());
                    K();
                    TL_iv.PageBlock pageBlock3 = mn0Var.b;
                    n = n(pageBlock3);
                    pw9 pw9Var2 = this.h;
                    if (n) {
                        pw9Var2.setVisibility(8);
                    } else {
                        h(pageBlock3);
                        pw9Var2.setTextSize(1, Math.max(8, xwa.S0 - 2));
                        pw9Var2.setTypeface(cn.r1("fonts/rmedium.ttf"));
                        pw9Var2.setTextColorKey(d7c.xi);
                        pw9Var2.setAccentHint(true);
                        pw9Var2.setHint(uo6.M0(2131753973, null));
                        if (pageBlock3 instanceof TL_iv.pageBlockPullquote) {
                            pw9Var2.setGravity(49);
                        } else {
                            pw9Var2.setGravity(8388659);
                        }
                        if (!String.valueOf(pw9Var2.getText()).equals(x2a.l(i(pageBlock3)))) {
                            pw9Var2.setTextSilently(s24.m(x2a.r(i(pageBlock3), null, true), pw9Var2.getPaint().getFontMetricsInt(), false, null, 0));
                            pw9Var2.f();
                        }
                        G();
                    }
                    B();
                }
                pw9Var.setInputType(147457);
                pw9Var.setAllowNewlines(false);
                pw9Var.setSoftEnterNewline(true);
                pw9Var.setGravity(49);
                pw9Var.setCenterEmptyHint(true);
                setPadding(cn.M(40.0f), cn.M(16.0f), cn.M(40.0f), cn.M(16.0f));
                pw9Var.setTextSize(1, Math.max(8, i - 2));
                pw9Var.setTypeface(cn.r1("fonts/ritalic.ttf"));
                pw9Var.setAccentHint(true);
            }
        }
        f2 = 24.0f;
        c = clf.c(mn0Var);
        int d2 = clf.d(mn0Var);
        if (c <= 0) {
        }
        z2 = mn0Var.b instanceof TL_iv.pageBlockPreformatted;
        int paddingTop2 = getPaddingTop();
        int paddingBottom2 = getPaddingBottom();
        if (mn0Var.n) {
        }
        if (mn0Var.o) {
        }
        if (z2) {
        }
        if (uo6.a0) {
        }
        a(mn0Var);
        J(mn0Var.b, false);
        if (!String.valueOf(pw9Var.getText()).equals(y(mn0Var.b))) {
        }
        D(pw9Var.getText());
        K();
        TL_iv.PageBlock pageBlock32 = mn0Var.b;
        n = n(pageBlock32);
        pw9 pw9Var22 = this.h;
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
        pw9 pw9Var;
        float f;
        f5c textSelectionHelper;
        float f2;
        float f3;
        Canvas canvas3;
        float f4;
        int i;
        mn0 mn0Var = this.y;
        Paint paint = this.d0;
        LinearLayout linearLayout = this.b;
        z6c z6cVar = this.a;
        pw9 pw9Var2 = this.f;
        if (mn0Var != null) {
            TL_iv.PageBlock pageBlock = mn0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                paint.setColor(d7c.u0(d7c.gl, z6cVar));
                int c = clf.c(this.y);
                int d = clf.d(this.y);
                int width = getWidth();
                if (c > 0 || d > 0) {
                    int M = cn.M(16.0f) + c;
                    int M2 = cn.M(16.0f) + d;
                    i = uo6.a0 ? M2 : M;
                    int width2 = getWidth();
                    if (!uo6.a0) {
                        M = M2;
                    }
                    width = width2 - M;
                } else {
                    i = 0;
                }
                float M3 = (i > 0 || width < getWidth()) ? cn.M(8.0f) : 0;
                pw9Var = pw9Var2;
                canvas2 = canvas;
                canvas2.drawRoundRect(i, cn.M(7.0f), width, getHeight() - cn.M(7.0f), M3, M3, paint);
            } else {
                pw9Var = pw9Var2;
                if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                    if (this.N == null) {
                        sr9 sr9Var = new sr9(this);
                        this.N = sr9Var;
                        sr9Var.a(null, null, null, this.a, 1);
                        clf.a(this.N, z6cVar);
                    }
                    RectF rectF = cn.P;
                    rectF.set(cn.M(16.0f), cn.M(8.0f), getWidth() - cn.M(16.0f), getHeight() - cn.M(8.0f));
                    float floor = (float) Math.floor(xwa.U0 / 3.0f);
                    canvas3 = canvas;
                    this.N.c(floor, floor, floor, 1.0f, canvas3, rectF);
                    this.N.f(canvas3, rectF, 1.0f);
                } else {
                    canvas3 = canvas;
                    if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                        if (this.N == null) {
                            sr9 sr9Var2 = new sr9(this);
                            this.N = sr9Var2;
                            sr9Var2.a(null, null, null, this.a, 1);
                            clf.a(this.N, z6cVar);
                        }
                        if (this.O == null) {
                            Drawable mutate = getContext().getResources().getDrawable(R.drawable.mini_quote).mutate();
                            this.O = mutate;
                            mutate.setColorFilter(new PorterDuffColorFilter(d7c.u0(d7c.xi, z6cVar), PorterDuff.Mode.SRC_IN));
                        }
                        Layout layout = pw9Var.getLayout();
                        float width3 = getWidth();
                        if (layout != null && !TextUtils.isEmpty(layout.getText())) {
                            f4 = 0.0f;
                            for (int i2 = 0; i2 < layout.getLineCount(); i2++) {
                                width3 = Math.min(width3, layout.getLineLeft(i2) + pw9Var.getPaddingLeft() + pw9Var.getLeft() + linearLayout.getLeft());
                                f4 = Math.max(f4, layout.getLineRight(i2) + pw9Var.getPaddingLeft() + pw9Var.getLeft() + linearLayout.getLeft());
                            }
                        } else if (pw9Var.getHint() != null) {
                            float measureText = pw9Var.getPaint().measureText(pw9Var.getHint().toString());
                            width3 = Math.min(width3, ((getWidth() - measureText) / 2.0f) + cn.M(2.0f));
                            f4 = Math.max(0.0f, ((getWidth() + measureText) / 2.0f) + cn.M(2.0f));
                        } else {
                            f4 = 0.0f;
                        }
                        pw9 pw9Var3 = this.h;
                        if (pw9Var3.getVisibility() == 0) {
                            Layout layout2 = pw9Var3.getLayout();
                            if (layout2 != null && !TextUtils.isEmpty(layout2.getText())) {
                                for (int i3 = 0; i3 < layout2.getLineCount(); i3++) {
                                    width3 = Math.min(width3, layout2.getLineLeft(i3) + pw9Var3.getPaddingLeft() + pw9Var3.getLeft());
                                    f4 = Math.max(f4, layout2.getLineRight(i3) + pw9Var3.getPaddingLeft() + pw9Var3.getLeft());
                                }
                            } else if (pw9Var3.getHint() != null) {
                                float measureText2 = pw9Var3.getPaint().measureText(pw9Var3.getHint().toString());
                                width3 = Math.min(width3, ((getWidth() - measureText2) / 2.0f) + cn.M(2.0f));
                                f4 = Math.max(f4, ((getWidth() + measureText2) / 2.0f) + cn.M(2.0f));
                            }
                        }
                        if (width3 < f4) {
                            float M4 = width3 - cn.M(30.0f);
                            float M5 = cn.M(30.0f) + f4;
                            float floor2 = (float) Math.floor(xwa.U0 / 2.0f);
                            int M6 = cn.M(8.0f);
                            int height = getHeight() - cn.M(8.0f);
                            RectF rectF2 = cn.P;
                            f = 2.0f;
                            rectF2.set(M4, M6, M5, height);
                            this.N.c(floor2, floor2, floor2, 1.0f, canvas3, rectF2);
                            canvas2 = canvas3;
                            canvas2.save();
                            int i4 = (int) M4;
                            this.O.setBounds(cn.M(8.0f) + i4, cn.M(7.0f) + M6, this.O.getIntrinsicWidth() + cn.M(8.0f) + i4, this.O.getIntrinsicHeight() + cn.M(7.0f) + M6);
                            canvas2.scale(-1.0f, -1.0f, this.O.getBounds().centerX(), this.O.getBounds().centerY());
                            this.O.draw(canvas2);
                            canvas2.restore();
                            canvas2.save();
                            int i5 = (int) M5;
                            this.O.setBounds((i5 - cn.M(8.0f)) - this.O.getIntrinsicWidth(), (height - cn.M(7.0f)) - this.O.getIntrinsicHeight(), i5 - cn.M(8.0f), height - cn.M(7.0f));
                            canvas2.scale(1.0f, -1.0f, this.O.getBounds().centerX(), this.O.getBounds().centerY());
                            this.O.draw(canvas2);
                            canvas2.restore();
                            if (this.c0) {
                                float width4 = getWidth();
                                float height2 = getHeight();
                                Layout layout3 = pw9Var.getLayout();
                                if (layout3 != null) {
                                    f2 = 0.0f;
                                    f3 = 0.0f;
                                    for (int i6 = 0; i6 < layout3.getLineCount(); i6++) {
                                        height2 = Math.min(height2, layout3.getLineTop(i6) + pw9Var.getPaddingTop() + getPaddingTop());
                                        width4 = Math.min(width4, layout3.getLineLeft(i6) + pw9Var.getPaddingLeft() + pw9Var.getLeft() + linearLayout.getLeft());
                                        f2 = Math.max(f2, layout3.getLineRight(i6) + pw9Var.getPaddingLeft() + pw9Var.getLeft() + linearLayout.getLeft());
                                        f3 = Math.max(height2, layout3.getLineBottom(i6) + pw9Var.getPaddingTop() + getPaddingTop());
                                    }
                                } else {
                                    f2 = 0.0f;
                                    f3 = 0.0f;
                                }
                                if (width4 < f2 && height2 < f3) {
                                    float M7 = width4 - cn.M(4.0f);
                                    paint.setColor(d7c.q1(0.05f, d7c.u0(d7c.A6, z6cVar)));
                                    canvas2.drawRoundRect(M7, height2 - cn.M(f), f2 + cn.M(4.0f), f3 + cn.M(f), cn.M(4.0f), cn.M(4.0f), paint);
                                }
                            }
                            s2a s2aVar = this.H;
                            textSelectionHelper = s2aVar == null ? ((jy9) s2aVar).a.getTextSelectionHelper() : null;
                            if (textSelectionHelper != null) {
                                ArrayList arrayList = this.r;
                                arrayList.clear();
                                g(arrayList);
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    p5c p5cVar = (p5c) arrayList.get(i7);
                                    canvas2.save();
                                    canvas2.translate(p5cVar.getX(), p5cVar.getY());
                                    textSelectionHelper.Y(canvas2, this, i7);
                                    canvas2.restore();
                                }
                            }
                            super.dispatchDraw(canvas);
                            if (m()) {
                                return;
                            }
                            if (this.P == null) {
                                this.P = new ok4(this);
                            }
                            TL_iv.pageBlockBlockquote pageblockblockquote = (TL_iv.pageBlockBlockquote) this.y.b;
                            int u0 = d7c.u0(d7c.xi, z6cVar);
                            int M8 = cn.M(3.333f);
                            this.P.c(canvas2, this.Q, jz6.z(16.0f, getWidth(), M8), jz6.z(8.0f, getHeight(), M8), u0, pageblockblockquote.collapsed, j());
                            return;
                        }
                    }
                }
                canvas2 = canvas3;
            }
        } else {
            canvas2 = canvas;
            pw9Var = pw9Var2;
        }
        f = 2.0f;
        if (this.c0) {
        }
        s2a s2aVar2 = this.H;
        if (s2aVar2 == null) {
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
                        s2a s2aVar = this.H;
                        if (s2aVar != null) {
                            az9 az9Var = ((jy9) s2aVar).a;
                            ox9 ox9Var = az9Var.U3;
                            if (ox9Var != null) {
                                ox9Var.g();
                            }
                            az9Var.s3.onContentChanged();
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
            pw9 pw9Var = this.h;
            if (pw9Var.getVisibility() == 0 && (layout = pw9Var.getLayout()) != null && layout.getLineCount() > 0) {
                if (this.P == null) {
                    this.P = new ok4(this);
                }
                int lineCount = layout.getLineCount() - 1;
                int measuredHeight = this.b.getMeasuredHeight() + getPaddingTop();
                float lineRight = layout.getLineRight(lineCount) + pw9Var.getPaddingLeft() + getPaddingLeft();
                float lineTop = layout.getLineTop(lineCount) + pw9Var.getPaddingTop() + measuredHeight;
                float lineBottom = layout.getLineBottom(lineCount) + pw9Var.getPaddingTop() + measuredHeight;
                int M = cn.M(3.333f);
                float z = jz6.z(16.0f, i, M);
                this.P.getClass();
                float M2 = z - ((cn.M(23.66f) + r6.a) + (cn.M(3.333f) << 1));
                this.P.getClass();
                int i3 = i2 - M;
                float M3 = i3 - cn.M(17.66f);
                float f = i3;
                boolean z2 = lineRight > M2;
                boolean z3 = lineBottom > M3 && lineTop < f;
                if (z2 && z3) {
                    return (int) Math.ceil(Math.max(0.0f, (((lineBottom + cn.M(4.0f)) + r9) + M) - i2));
                }
            }
        }
        return 0;
    }

    public final void f() {
        mn0 mn0Var = this.y;
        if (mn0Var != null) {
            h(mn0Var.b);
        }
        pw9 pw9Var = this.h;
        if (pw9Var.getVisibility() != 0) {
            pw9Var.setVisibility(0);
            requestLayout();
        }
        pw9Var.P();
        pw9Var.setSelection(pw9Var.length());
    }

    @Override // e5c
    public final void g(ArrayList arrayList) {
        Layout layout;
        pw9 pw9Var = this.f;
        Layout layout2 = pw9Var.getLayout();
        if (layout2 != null) {
            LinearLayout linearLayout = this.b;
            arrayList.add(new x1a(layout2, pw9Var.getPaddingLeft() + pw9Var.getLeft() + linearLayout.getLeft(), pw9Var.getPaddingTop() + pw9Var.getTop() + linearLayout.getTop(), (byte) 1));
        }
        pw9 pw9Var2 = this.h;
        if (pw9Var2.getVisibility() != 0 || (layout = pw9Var2.getLayout()) == null) {
            return;
        }
        arrayList.add(new x1a(layout, pw9Var2.getPaddingLeft() + pw9Var2.getLeft(), pw9Var2.getPaddingTop() + pw9Var2.getTop(), (byte) 2));
    }

    public pw9 getAuthorEditText() {
        return this.h;
    }

    public pw9 getEditText() {
        return this.f;
    }

    public mn0 getRow() {
        return this.y;
    }

    public ev4 getStyleDelegate() {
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
        mn0 mn0Var = this.y;
        return mn0Var != null && (mn0Var.b instanceof TL_iv.pageBlockBlockquote);
    }

    public final void o(boolean z) {
        s2a s2aVar;
        this.f.setHint(getHint());
        if (z || (s2aVar = this.H) == null) {
            return;
        }
        ((jy9) s2aVar).a.s3.i(this, null);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        H();
        pw9 pw9Var = this.h;
        if (pw9Var.getVisibility() == 8) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        LinearLayout linearLayout = this.b;
        linearLayout.layout(paddingLeft, paddingTop, linearLayout.getMeasuredWidth() + paddingLeft, linearLayout.getMeasuredHeight() + paddingTop);
        int measuredHeight = linearLayout.getMeasuredHeight() + paddingTop;
        pw9Var.layout(paddingLeft, measuredHeight, pw9Var.getMeasuredWidth() + paddingLeft, pw9Var.getMeasuredHeight() + measuredHeight);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        F();
        int size = View.MeasureSpec.getSize(i);
        pw9 pw9Var = this.h;
        if (pw9Var.getVisibility() == 8) {
            this.S = 0;
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
            return;
        }
        int max = Math.max(0, (size - getPaddingLeft()) - getPaddingRight());
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30);
        LinearLayout linearLayout = this.b;
        linearLayout.measure(makeMeasureSpec, 0);
        pw9Var.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30), 0);
        int paddingBottom = getPaddingBottom() + pw9Var.getMeasuredHeight() + linearLayout.getMeasuredHeight() + getPaddingTop();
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

    @Override // w6c
    public final void updateColors() {
        try {
            I();
            if (getBackground() instanceof hx9) {
                ((hx9) getBackground()).a(d7c.u0(d7c.X5, this.a));
                invalidate();
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public final void v() {
        mn0 mn0Var = this.y;
        if (mn0Var == null || !n(mn0Var.b)) {
            return;
        }
        TL_iv.PageBlock pageBlock = this.y.b;
        TL_iv.RichText f = x2a.f(this.h.getText());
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
        ok4 ok4Var = this.P;
        if (ok4Var != null) {
            return drawable == ((jp) ok4Var.e) || drawable == ((ii9) ok4Var.f);
        }
        return false;
    }

    public final void w() {
        mn0 mn0Var = this.y;
        if (mn0Var != null) {
            b(mn0Var.b, this.f.getText());
        }
    }
}
