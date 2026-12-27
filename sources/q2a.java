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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class q2a extends FrameLayout implements ypd, god {
    public n2a H;
    public boolean I;
    public boolean J;
    public mx9 K;
    public String L;
    public int M;
    public nr9 N;
    public Drawable O;
    public ik4 P;
    public final RectF Q;
    public boolean R;
    public int S;
    public sm T;
    public int U;
    public int V;
    public boolean W;
    public final bqd a;
    public Drawable a0;
    public final LinearLayout b;
    public int b0;
    public final View c;
    public boolean c0;
    public final w8 d;
    public final Paint d0;
    public final v69 e;
    public final jw9 f;
    public final jw9 h;
    public boolean n;
    public final ArrayList r;
    public LinearLayout s;
    public TextView w;
    public ImageView x;
    public jn0 y;

    public q2a(Context context, bqd bqdVar) {
        super(context);
        this.r = new ArrayList();
        this.Q = new RectF();
        this.U = -1;
        this.V = -1;
        final byte b = 1;
        this.d0 = new Paint(1);
        this.a = bqdVar;
        setPadding(an.M(16.0f), an.M(5.0f), an.M(16.0f), an.M(4.66f));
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
        w8Var.setPaddingRelative(an.M(6.0f), 0, 0, 0);
        w8Var.setSingleLine(true);
        w8Var.setIncludeFontPadding(false);
        w8Var.setTextSize(1, 16.0f);
        linearLayout.addView(w8Var, hyg.o(18, -2));
        v69 v69Var = new v69(context, bqdVar);
        this.e = v69Var;
        v69Var.setVisibility(8);
        v69Var.setOnClickListener(new i2a(this, b2));
        linearLayout.addView(v69Var, hyg.o(18, -2));
        jw9 jw9Var = new jw9(context, bqdVar);
        this.f = jw9Var;
        jw9Var.setPadding(an.M(2.0f), 0, an.M(2.0f), 0);
        jw9Var.setListener(new l2a(this));
        jw9Var.setDelegate(new l04(this) { // from class: j2a
            public final /* synthetic */ q2a b;

            {
                this.b = this;
            }

            @Override // l04
            public final void h() {
                byte b3 = b2;
                q2a q2aVar = this.b;
                switch (b3) {
                    case 0:
                        if (!q2aVar.W && q2aVar.y != null) {
                            q2aVar.K();
                            q2a.b(q2aVar.y.b, q2aVar.f.getText());
                            n2a n2aVar = q2aVar.H;
                            if (n2aVar != null) {
                                ((ey9) n2aVar).a.f4();
                                break;
                            }
                        }
                        break;
                    default:
                        if (q2aVar.y != null) {
                            q2aVar.v();
                            n2a n2aVar2 = q2aVar.H;
                            if (n2aVar2 != null) {
                                ((ey9) n2aVar2).a.f4();
                                break;
                            }
                        }
                        break;
                }
            }
        });
        jw9Var.setOnFocusChangeListener(new lv0(this, (byte) 17));
        linearLayout.addView(jw9Var, hyg.l(1.0f, 0, -2));
        addView(linearLayout, hyg.e(-1, -2, 51));
        jw9 jw9Var2 = new jw9(context, bqdVar);
        this.h = jw9Var2;
        jw9Var2.setPadding(an.M(2.0f), an.M(2.0f), an.M(2.0f), an.M(1.0f));
        jw9Var2.setAllowNewlines(false);
        jw9Var2.setInputType(147457);
        jw9Var2.setListener(new m2a(this));
        jw9Var2.setDelegate(new l04(this) { // from class: j2a
            public final /* synthetic */ q2a b;

            {
                this.b = this;
            }

            @Override // l04
            public final void h() {
                byte b3 = b;
                q2a q2aVar = this.b;
                switch (b3) {
                    case 0:
                        if (!q2aVar.W && q2aVar.y != null) {
                            q2aVar.K();
                            q2a.b(q2aVar.y.b, q2aVar.f.getText());
                            n2a n2aVar = q2aVar.H;
                            if (n2aVar != null) {
                                ((ey9) n2aVar).a.f4();
                                break;
                            }
                        }
                        break;
                    default:
                        if (q2aVar.y != null) {
                            q2aVar.v();
                            n2a n2aVar2 = q2aVar.H;
                            if (n2aVar2 != null) {
                                ((ey9) n2aVar2).a.f4();
                                break;
                            }
                        }
                        break;
                }
            }
        });
        jw9Var2.setVisibility(8);
        addView(jw9Var2, hyg.e(-1, -2, 51));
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
        pageBlock.text = s2a.f(charSequence);
    }

    public static void c(TL_iv.PageBlock pageBlock, String str) {
        TL_iv.textPlain textplain = new TL_iv.textPlain();
        textplain.text = str;
        pageBlock.text = textplain;
    }

    private String getHint() {
        jn0 jn0Var = this.y;
        if (jn0Var != null) {
            TL_iv.PageBlock pageBlock = jn0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockHeading1) {
                return oo6.M0(jn0Var.p ? 2131753967 : 2131753983, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockHeading2) {
                return oo6.M0(2131753982, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockHeading3) {
                return oo6.M0(2131753981, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockHeading4) {
                return oo6.M0(2131753980, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockHeading5) {
                return oo6.M0(2131753979, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockHeading6) {
                return oo6.M0(2131753978, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                return oo6.M0(2131753972, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                return oo6.M0(2131753969, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                return oo6.M0(2131753969, null);
            }
            if (jn0Var.q) {
                return oo6.M0(2131753968, null);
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

    public static boolean k(jw9 jw9Var, int i, int i2, int i3, int i4) {
        return jw9Var.length() == 0 && i3 >= i && i3 <= jw9Var.getWidth() + i && i4 >= i2 && i4 <= jw9Var.getHeight() + i2;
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

    public static p2a q(jn0 jn0Var, String str) {
        int i;
        int i2;
        char charAt;
        char charAt2;
        if (str == null || jn0Var == null) {
            return null;
        }
        String trim = str.trim();
        int i3 = 2;
        if (trim.length() == 3 && (((charAt2 = trim.charAt(0)) == '-' || charAt2 == '*' || charAt2 == '_') && trim.charAt(1) == charAt2 && trim.charAt(2) == charAt2)) {
            return new p2a(new TL_iv.pageBlockDivider(), 0, 0);
        }
        String lowerCase = trim.toLowerCase();
        if (lowerCase.length() == 3 && lowerCase.charAt(0) == '/' && lowerCase.charAt(1) == 'h' && (charAt = lowerCase.charAt(2)) >= '1' && charAt <= '6') {
            return new p2a(u(charAt - '0'), jn0Var.c, jn0Var.d);
        }
        if (lowerCase.equals("/code") || lowerCase.equals("/pre") || lowerCase.equals("/preformatted")) {
            return new p2a(new TL_iv.pageBlockPreformatted(), 0, 0);
        }
        if (lowerCase.equals("/footer")) {
            return new p2a(new TL_iv.pageBlockFooter(), 0, 0);
        }
        if (lowerCase.equals("/quote") || lowerCase.equals("/blockquote")) {
            TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
            pageblockblockquote.caption = new TL_iv.textEmpty();
            return new p2a(pageblockblockquote, 0, 0);
        }
        if (lowerCase.equals("/pullquote")) {
            TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
            pageblockpullquote.caption = new TL_iv.textEmpty();
            return new p2a(pageblockpullquote, 0, 0);
        }
        if (!lowerCase.equals("/table") && !lowerCase.startsWith("/table ")) {
            return null;
        }
        if (lowerCase.length() > 7) {
            String trim2 = lowerCase.substring(7).trim();
            int indexOf = trim2.indexOf(q28.E1);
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
                return new p2a(t(i3, i), 0, 0);
            }
        }
        i = 2;
        return new p2a(t(i3, i), 0, 0);
    }

    public static p2a r(jn0 jn0Var, String str) {
        int length;
        char charAt;
        if (jn0Var == null || str == null || (length = str.length()) < 2) {
            return null;
        }
        int i = length - 1;
        if (str.charAt(i) != ' ') {
            return null;
        }
        TL_iv.PageBlock pageBlock = jn0Var.b;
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
            return new p2a(u(i2), jn0Var.c, jn0Var.d);
        }
        if (!z) {
            return null;
        }
        if (jn0Var.c == 0 && length == 2) {
            char charAt2 = str.charAt(0);
            if (charAt2 == '-' || charAt2 == '*' || charAt2 == '+') {
                TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                c(pageblockparagraph, "");
                return new p2a(pageblockparagraph, 1, 0);
            }
            if (charAt2 == '|') {
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                return new p2a(pageblockblockquote, 0, 0);
            }
        }
        if (jn0Var.c == 0 && length == 3 && str.charAt(0) == '[' && str.charAt(1) == ']') {
            return s(false);
        }
        if (jn0Var.c == 0 && length == 4 && str.charAt(0) == '[' && str.charAt(2) == ']') {
            char charAt3 = str.charAt(1);
            if (charAt3 == ' ') {
                return s(false);
            }
            if (charAt3 == 'x' || charAt3 == 'X') {
                return s(true);
            }
        }
        if (jn0Var.c == 0 && length == 3 && Character.isDigit(str.charAt(0)) && ((charAt = str.charAt(1)) == '.' || charAt == ')')) {
            TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
            c(pageblockparagraph2, "");
            return new p2a(pageblockparagraph2, 1, 1);
        }
        if (jn0Var.c != 0 || length != 4) {
            return null;
        }
        char charAt4 = str.charAt(0);
        if ((charAt4 == '-' || charAt4 == '*' || charAt4 == '_') && str.charAt(1) == charAt4 && str.charAt(2) == charAt4) {
            return new p2a(new TL_iv.pageBlockDivider(), 0, 0);
        }
        if (charAt4 == '`' && str.charAt(1) == '`' && str.charAt(2) == '`') {
            return new p2a(new TL_iv.pageBlockPreformatted(), 0, 0);
        }
        return null;
    }

    public static p2a s(boolean z) {
        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
        c(pageblockparagraph, "");
        return new p2a(pageblockparagraph, 1, 0, true, z);
    }

    public static TL_iv.pageBlockTable t(int i, int i2) {
        TL_iv.pageBlockTable pageblocktable = new TL_iv.pageBlockTable();
        pageblocktable.bordered = true;
        pageblocktable.striped = false;
        pageblocktable.title = new TL_iv.textEmpty();
        pageblocktable.rows = new ArrayList<>();
        for (int i3 = 0; i3 < i; i3++) {
            d5c d5cVar = new d5c();
            d5cVar.cells = new ArrayList<>();
            for (int i4 = 0; i4 < i2; i4++) {
                d5cVar.cells.add(hld.f());
            }
            pageblocktable.rows.add(d5cVar);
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

    public static boolean x(jw9 jw9Var, int i, int i2, int i3, int i4) {
        int lineForVertical;
        Layout layout = jw9Var.getLayout();
        if (layout != null && jw9Var.length() != 0) {
            int paddingLeft = i3 - (jw9Var.getPaddingLeft() + i);
            int paddingTop = i4 - (jw9Var.getPaddingTop() + i2);
            if (paddingTop >= 0 && paddingTop < layout.getHeight() && (lineForVertical = layout.getLineForVertical(paddingTop)) >= 0 && lineForVertical < layout.getLineCount()) {
                int M = an.M(24.0f);
                int max = Math.max(0, (jw9Var.getWidth() - jw9Var.getPaddingLeft()) - jw9Var.getPaddingRight());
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
        return s2a.l(pageBlock.text);
    }

    public static SpannableStringBuilder z(TL_iv.PageBlock pageBlock) {
        if (pageBlock == null) {
            return null;
        }
        return s2a.r(pageBlock.text, pageBlock, true);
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
        jn0 jn0Var = this.y;
        byte b = 1;
        if (jn0Var != null) {
            TL_iv.PageBlock pageBlock = jn0Var.b;
            if ((pageBlock instanceof TL_iv.pageBlockPreformatted) && !TextUtils.isEmpty(((TL_iv.pageBlockPreformatted) pageBlock).language)) {
                mx9 mx9Var = new mx9(this, b);
                this.K = mx9Var;
                postDelayed(mx9Var, 100L);
                return;
            }
        }
        this.M++;
        Editable text = this.f.getText();
        if (text != null) {
            for (mo2 mo2Var : (mo2[]) text.getSpans(0, text.length(), mo2.class)) {
                text.removeSpan(mo2Var);
            }
        }
        this.L = null;
    }

    public final void C(rv9 rv9Var) {
        if (this.H == null || this.y == null || rv9Var == null) {
            return;
        }
        List<String> list = rv9Var.c;
        if (list.isEmpty()) {
            return;
        }
        for (String str : list) {
            int p = p(str);
            if (p != 0) {
                ((ey9) this.H).c(this.y, p);
                return;
            }
            p2a q = q(this.y, str);
            if (q == null) {
                q = r(this.y, jl4.q(str, " "));
            }
            if (q != null) {
                ((ey9) this.H).d(this.y, q.a, q.b, q.c, q.d, q.e);
                return;
            }
        }
    }

    public final void D(Editable editable) {
        jn0 jn0Var = this.y;
        if (jn0Var != null && uy9.H3(jn0Var.b) && g09.B(editable)) {
            jw9 jw9Var = this.f;
            Paint.FontMetricsInt fontMetricsInt = jw9Var.getPaint().getFontMetricsInt();
            int max = Math.max(1, Math.round((jw9Var.getTextSize() * 0.85f) / 1.2f));
            for (l24 l24Var : (l24[]) editable.getSpans(0, editable.length(), l24.class)) {
                l24Var.b = 0.85f;
            }
            for (ao aoVar : (ao[]) editable.getSpans(0, editable.length(), ao.class)) {
                aoVar.replaceFontMetrics(fontMetricsInt);
                aoVar.setSize(max);
            }
        }
    }

    public final void F() {
        n2a n2aVar;
        jn0 jn0Var = this.y;
        if (jn0Var == null || jn0Var.c <= 0 || (n2aVar = this.H) == null) {
            return;
        }
        int b = ((ey9) n2aVar).b(jn0Var);
        int a = ((ey9) this.H).a(this.y);
        jn0 jn0Var2 = this.y;
        if (jn0Var2.n) {
            b = jn0Var2.l <= 0 ? 0 : an.M(((r0 - 1) << 4) + 10);
        }
        jn0 jn0Var3 = this.y;
        if (jn0Var3.o) {
            a = jn0Var3.m <= 0 ? 0 : an.M(((r1 - 1) << 4) + 10);
        }
        if (b == getPaddingTop() && a == getPaddingBottom()) {
            return;
        }
        setPadding(getPaddingLeft(), b, getPaddingRight(), a);
    }

    public final void G() {
        jn0 jn0Var = this.y;
        jw9 jw9Var = this.f;
        jw9 jw9Var2 = this.h;
        if (jn0Var != null && n(jn0Var.b) && (jw9Var.length() > 0 || jw9Var2.length() > 0)) {
            if (jw9Var2.getVisibility() != 0) {
                jw9Var2.setVisibility(0);
                requestLayout();
                return;
            }
            return;
        }
        if (jw9Var2.getVisibility() != 8) {
            if (jw9Var2.isFocused()) {
                jw9Var.requestFocus();
            }
            jw9Var2.setVisibility(8);
            requestLayout();
        }
    }

    public final void H() {
        int i;
        Layout layout;
        int lineStart;
        jw9 jw9Var = this.f;
        if (jw9Var.getText() != null) {
            Editable text = jw9Var.getText();
            int i2 = -1;
            if (!m() || !((TL_iv.pageBlockBlockquote) this.y.b).collapsed || (layout = jw9Var.getLayout()) == null || layout.getLineCount() <= 3 || (lineStart = layout.getLineStart(3)) >= (i = text.length())) {
                i = -1;
            } else {
                i2 = lineStart;
            }
            if (i2 == this.U && i == this.V) {
                return;
            }
            this.W = true;
            try {
                sm smVar = this.T;
                if (smVar != null) {
                    text.removeSpan(smVar);
                }
                if (i2 >= 0) {
                    sm smVar2 = this.T;
                    if (smVar2 == null) {
                        smVar2 = new sm(this, (byte) 2);
                        this.T = smVar2;
                    }
                    text.setSpan(smVar2, i2, i, 33);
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
        jw9 jw9Var = this.h;
        if (jw9Var != null) {
            jw9Var.updateColors();
        }
        int i = fqd.A6;
        bqd bqdVar = this.a;
        this.d.setTextColor(fqd.u0(i, bqdVar));
        if (this.O != null) {
            int u0 = fqd.u0(fqd.xi, bqdVar);
            Drawable drawable = this.O;
            if (drawable != this.a0 || u0 != this.b0) {
                this.a0 = drawable;
                this.b0 = u0;
                drawable.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            }
        }
        nr9 nr9Var = this.N;
        if (nr9Var != null) {
            e4h.a(nr9Var, bqdVar);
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
            an.F2(linearLayout);
            this.s = null;
        }
        if (this.s == null) {
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            this.s = linearLayout2;
            linearLayout2.setOrientation(0);
            LinearLayout linearLayout3 = this.s;
            int i = fqd.c6;
            hrd.R(linearLayout3, fqd.W(fqd.u0(i, this.a), an.M(3.0f), an.M(3.0f)), null, hrd.M(i), this.a);
            this.s.setPadding(an.M(6.0f), an.M(2.0f), an.M(2.0f), an.M(2.0f));
            addView(this.s, hyg.d(-2, -2.0f, 53, 0.0f, -15.0f, -5.0f, 0.0f));
            TextView textView = new TextView(getContext());
            this.w = textView;
            byte b = 1;
            textView.setTextSize(1, 12.0f);
            this.w.setGravity(17);
            this.s.addView(this.w, hyg.t(-2, -2, 16, 0, 0, 0, 0));
            ImageView imageView = new ImageView(getContext());
            this.x = imageView;
            imageView.setImageResource(R.drawable.arrows_select);
            this.s.addView(this.x, hyg.s(16, 16, 16, 0.0f, 0.66f, 0.0f, 0.0f));
            x29 x29Var = to2.a;
            synchronized (x29Var.a) {
                if (!x29Var.f) {
                    x29Var.b.execute(new s29(x29Var, (byte) 1));
                }
            }
            this.s.setOnClickListener(new i2a(this, b));
            this.s.setOnLongClickListener(new k2a());
        }
        String str = ((TL_iv.pageBlockPreformatted) pageBlock).language;
        int i2 = fqd.A6;
        fqd.q1(TextUtils.isEmpty(str) ? 0.5f : 0.75f, fqd.u0(i2, this.a));
        drd K = hrd.K(TextUtils.isEmpty(str) ? 0.5f : 0.75f, i2);
        ImageView imageView2 = this.x;
        bqd bqdVar = this.a;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        int i3 = K.a;
        float f = K.d;
        int P = hrd.P(i3, -1, 2, f, bqdVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView2.setColorFilter(porterDuffColorFilter);
        hrd.N(imageView2, 5, i3, -1, 2, f, bqdVar, P, porterDuffColorFilter).h = mode;
        hrd.Y(this.w, K, this.a);
        boolean isEmpty = TextUtils.isEmpty(str);
        TextView textView2 = this.w;
        if (isEmpty) {
            textView2.setText(oo6.M0(2131753970, null));
        } else {
            textView2.setText(eh7.b(str));
        }
        this.s.setVisibility(0);
    }

    public final void K() {
        jn0 jn0Var = this.y;
        boolean z = false;
        if (jn0Var != null && jn0Var.d > 0) {
            jw9 jw9Var = this.f;
            if (jw9Var.length() > 0 && (jw9Var.c(0, 1) & 1) != 0) {
                z = true;
            }
        }
        this.d.setTypeface(z ? an.o() : null);
        jn0 jn0Var2 = this.y;
        if (jn0Var2 == null || jn0Var2.d <= 0) {
            return;
        }
        a(jn0Var2);
    }

    public final void a(jn0 jn0Var) {
        int d;
        int i;
        jn0 jn0Var2;
        int i2;
        int i3 = jn0Var.c;
        v69 v69Var = this.e;
        w8 w8Var = this.d;
        View view = this.c;
        if (i3 <= 0) {
            view.setVisibility(8);
            w8Var.setVisibility(8);
            v69Var.setVisibility(8);
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        layoutParams.width = an.M(24.0f) * (i3 - 1);
        view.setLayoutParams(layoutParams);
        view.setVisibility(i3 > 1 ? 0 : 8);
        if (jn0Var.e) {
            w8Var.setVisibility(8);
            v69Var.setVisibility(0);
            ((CheckBoxBase) v69Var.b).f(-1, jn0Var.f, false);
            return;
        }
        v69Var.setVisibility(8);
        w8Var.setVisibility(0);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) w8Var.getLayoutParams();
        if (jn0Var.d == 0) {
            d = an.M(18.0f);
        } else {
            n2a n2aVar = this.H;
            if (n2aVar != null) {
                TextPaint paint = w8Var.getPaint();
                ArrayList arrayList = ((ey9) n2aVar).a.w3;
                int indexOf = arrayList.indexOf(jn0Var);
                if (indexOf < 0 || (i = jn0Var.c) <= 0 || jn0Var.d <= 0) {
                    d = cz6.d(10.0f, (int) Math.ceil(paint.measureText(uwb.j(new StringBuilder(), jn0Var.d, "."))), an.M(28.0f));
                } else {
                    int i4 = indexOf;
                    while (i4 > 0) {
                        jn0 jn0Var3 = (jn0) arrayList.get(i4 - 1);
                        int i5 = jn0Var3.c;
                        if (i5 < i || (i5 == i && jn0Var3.d <= 0)) {
                            break;
                        } else {
                            i4--;
                        }
                    }
                    int i6 = indexOf + 1;
                    while (i6 < arrayList.size() && (i2 = (jn0Var2 = (jn0) arrayList.get(i6)).c) >= i && (i2 != i || jn0Var2.d > 0)) {
                        i6++;
                    }
                    Paint paint2 = new Paint(paint);
                    paint2.setTypeface(an.o());
                    float f = 0.0f;
                    while (i4 < i6) {
                        jn0 jn0Var4 = (jn0) arrayList.get(i4);
                        if (jn0Var4.c == i && jn0Var4.d > 0) {
                            f = Math.max(f, paint2.measureText(jn0Var4.d + "."));
                        }
                        i4++;
                    }
                    d = cz6.d(10.0f, (int) Math.ceil(f), an.M(28.0f));
                }
            } else {
                int M = an.M(28.0f);
                TextPaint paint3 = w8Var.getPaint();
                d = cz6.d(10.0f, (int) Math.ceil(paint3.measureText(jn0Var.d + ".")), M);
            }
        }
        if (layoutParams2.width != d) {
            layoutParams2.width = d;
            w8Var.setLayoutParams(layoutParams2);
        }
        w8Var.setText(jn0Var.d == 0 ? "" : uwb.j(new StringBuilder(), jn0Var.d, "."));
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.xi));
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
    public final void d(jn0 jn0Var, n2a n2aVar, boolean z) {
        float f;
        float f2;
        jn0 jn0Var2;
        int c;
        boolean z2;
        boolean n;
        SpannableStringBuilder spannableStringBuilder;
        this.y = jn0Var;
        this.H = n2aVar;
        this.I = z;
        this.V = -1;
        this.U = -1;
        TL_iv.PageBlock pageBlock = jn0Var.b;
        jw9 jw9Var = this.f;
        jw9Var.setBlock(pageBlock);
        TL_iv.PageBlock pageBlock2 = jn0Var.b;
        int i = pwa.S0;
        jw9Var.setCenterEmptyHint(false);
        jw9Var.setHint(getHint());
        jw9Var.setTextColorKey(fqd.A6);
        jw9Var.setLineSpacing(0.0f, 1.0f);
        if (pageBlock2 instanceof TL_iv.pageBlockPreformatted) {
            f = 8.0f;
            setPadding(an.M(16.0f), an.M(31.0f), an.M(16.0f), an.M(19.0f));
            jw9Var.setInputType(655505);
            jw9Var.setAllowNewlines(true);
            jw9Var.setSoftEnterNewline(false);
            jw9Var.setGravity(8388659);
            jw9Var.setTextSize(1, i - 1);
            jw9Var.setTypeface(Typeface.MONOSPACE);
            jw9Var.setLineSpacing(jw9Var.getPaint().getFontSpacing() * 0.3f, 1.0f);
            jw9Var.setAccentHint(false);
        } else {
            f = 8.0f;
            if (pageBlock2 instanceof TL_iv.pageBlockBlockquote) {
                jw9Var.setInputType(147457);
                jw9Var.setAllowNewlines(false);
                jw9Var.setSoftEnterNewline(false);
                jw9Var.setGravity(8388659);
                setPadding(an.M(28.0f), an.M(16.0f), an.M(24.0f), an.M(16.0f));
                jw9Var.setTextSize(1, Math.max(8, i - 2));
                jw9Var.setTypeface(null);
                jw9Var.setAccentHint(true);
            } else {
                if (!(pageBlock2 instanceof TL_iv.pageBlockPullquote)) {
                    jw9Var.setInputType(147457);
                    jw9Var.setAllowNewlines(false);
                    jw9Var.setSoftEnterNewline(false);
                    jw9Var.setGravity(8388659);
                    boolean z3 = pageBlock2 instanceof TL_iv.pageBlockHeading1;
                    boolean z4 = z3 || (pageBlock2 instanceof TL_iv.pageBlockHeading2) || (pageBlock2 instanceof TL_iv.pageBlockHeading3) || (pageBlock2 instanceof TL_iv.pageBlockHeading4) || (pageBlock2 instanceof TL_iv.pageBlockHeading5) || (pageBlock2 instanceof TL_iv.pageBlockHeading6);
                    f2 = 24.0f;
                    setPadding(an.M(16.0f), an.M(z4 ? 11.0f : 5.0f), an.M(16.0f), an.M(z4 ? 7.0f : 4.66f));
                    jn0 jn0Var3 = this.y;
                    if (jn0Var3 != null && jn0Var3.c > 0) {
                        int M = an.M(16.0f);
                        n2a n2aVar2 = this.H;
                        int b = n2aVar2 != null ? ((ey9) n2aVar2).b(this.y) : an.M(8.0f);
                        int M2 = an.M(16.0f);
                        n2a n2aVar3 = this.H;
                        setPadding(M, b, M2, n2aVar3 != null ? ((ey9) n2aVar3).a(this.y) : an.M(11.0f));
                    }
                    if (z3) {
                        jw9Var.setTextSize(1, i + 3);
                        jw9Var.setTypeface(an.r1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockHeading2) {
                        jw9Var.setTextSize(1, i + 2);
                        jw9Var.setTypeface(an.r1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockHeading3) {
                        jw9Var.setTextSize(1, i + 1);
                        jw9Var.setTypeface(an.r1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockHeading4) {
                        jw9Var.setTextSize(1, i);
                        jw9Var.setTypeface(an.r1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockHeading5) {
                        jw9Var.setTextSize(1, i - 1);
                        jw9Var.setTypeface(an.r1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockHeading6) {
                        jw9Var.setTextSize(1, i - 2);
                        jw9Var.setTypeface(an.r1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockFooter) {
                        jw9Var.setTextSize(1, i - 2);
                        jw9Var.setTypeface(null);
                        jw9Var.setTextColorKey(fqd.Jd);
                    } else {
                        jw9Var.setTextSize(1, (!(pageBlock2 instanceof TL_iv.pageBlockParagraph) || (jn0Var2 = this.y) == null || jn0Var2.k.isEmpty()) ? i : Math.max(8, i - 2));
                        jw9Var.setTypeface(null);
                    }
                    jw9Var.setAccentHint(false);
                    c = e4h.c(jn0Var);
                    int d = e4h.d(jn0Var);
                    if (c <= 0 || d > 0) {
                        z2 = jn0Var.b instanceof TL_iv.pageBlockPreformatted;
                        int paddingTop = getPaddingTop();
                        int paddingBottom = getPaddingBottom();
                        if (jn0Var.n) {
                            paddingTop = (jn0Var.l <= 0 ? 0 : an.M(((r7 - 1) << 4) + 10)) + (z2 ? an.M(f2) : 0);
                        }
                        if (jn0Var.o) {
                            paddingBottom = jn0Var.m <= 0 ? 0 : an.M(((r8 - 1) << 4) + 10);
                        }
                        if (z2) {
                            c += an.M(f);
                            d += an.M(f);
                        }
                        if (oo6.a0) {
                            setPadding(getPaddingLeft() + c, paddingTop, getPaddingRight() + d, paddingBottom);
                        } else {
                            setPadding(getPaddingLeft() + d, paddingTop, getPaddingRight() + c, paddingBottom);
                        }
                    }
                    a(jn0Var);
                    J(jn0Var.b, false);
                    if (!String.valueOf(jw9Var.getText()).equals(y(jn0Var.b))) {
                        SpannableStringBuilder z5 = z(jn0Var.b);
                        if (uy9.H3(jn0Var.b)) {
                            SpannableString spannableString = new SpannableString(z5);
                            s2a.o(spannableString, 0, spannableString.length(), 1, false, null);
                            s2a.o(spannableString, 0, spannableString.length(), 2, false, null);
                            spannableStringBuilder = spannableString;
                        } else {
                            spannableStringBuilder = z5;
                        }
                        jw9Var.setTextSilently(o24.n(spannableStringBuilder, jw9Var.getPaint().getFontMetricsInt(), false, null, 0, uy9.H3(jn0Var.b) ? 0.85f : 1.0f, 0));
                        D(jw9Var.getText());
                        jw9Var.f();
                        this.L = null;
                    }
                    D(jw9Var.getText());
                    K();
                    TL_iv.PageBlock pageBlock3 = jn0Var.b;
                    n = n(pageBlock3);
                    jw9 jw9Var2 = this.h;
                    if (n) {
                        jw9Var2.setVisibility(8);
                    } else {
                        h(pageBlock3);
                        jw9Var2.setTextSize(1, Math.max(8, pwa.S0 - 2));
                        jw9Var2.setTypeface(an.r1("fonts/rmedium.ttf"));
                        jw9Var2.setTextColorKey(fqd.xi);
                        jw9Var2.setAccentHint(true);
                        jw9Var2.setHint(oo6.M0(2131753973, null));
                        if (pageBlock3 instanceof TL_iv.pageBlockPullquote) {
                            jw9Var2.setGravity(49);
                        } else {
                            jw9Var2.setGravity(8388659);
                        }
                        if (!String.valueOf(jw9Var2.getText()).equals(s2a.l(i(pageBlock3)))) {
                            jw9Var2.setTextSilently(o24.m(s2a.r(i(pageBlock3), null, true), jw9Var2.getPaint().getFontMetricsInt(), false, null, 0));
                            jw9Var2.f();
                        }
                        G();
                    }
                    B();
                }
                jw9Var.setInputType(147457);
                jw9Var.setAllowNewlines(false);
                jw9Var.setSoftEnterNewline(true);
                jw9Var.setGravity(49);
                jw9Var.setCenterEmptyHint(true);
                setPadding(an.M(40.0f), an.M(16.0f), an.M(40.0f), an.M(16.0f));
                jw9Var.setTextSize(1, Math.max(8, i - 2));
                jw9Var.setTypeface(an.r1("fonts/ritalic.ttf"));
                jw9Var.setAccentHint(true);
            }
        }
        f2 = 24.0f;
        c = e4h.c(jn0Var);
        int d2 = e4h.d(jn0Var);
        if (c <= 0) {
        }
        z2 = jn0Var.b instanceof TL_iv.pageBlockPreformatted;
        int paddingTop2 = getPaddingTop();
        int paddingBottom2 = getPaddingBottom();
        if (jn0Var.n) {
        }
        if (jn0Var.o) {
        }
        if (z2) {
        }
        if (oo6.a0) {
        }
        a(jn0Var);
        J(jn0Var.b, false);
        if (!String.valueOf(jw9Var.getText()).equals(y(jn0Var.b))) {
        }
        D(jw9Var.getText());
        K();
        TL_iv.PageBlock pageBlock32 = jn0Var.b;
        n = n(pageBlock32);
        jw9 jw9Var22 = this.h;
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
        jw9 jw9Var;
        float f;
        hod textSelectionHelper;
        float f2;
        float f3;
        Canvas canvas3;
        float f4;
        int i;
        jn0 jn0Var = this.y;
        Paint paint = this.d0;
        LinearLayout linearLayout = this.b;
        bqd bqdVar = this.a;
        jw9 jw9Var2 = this.f;
        if (jn0Var != null) {
            TL_iv.PageBlock pageBlock = jn0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                paint.setColor(fqd.u0(fqd.gl, bqdVar));
                int c = e4h.c(this.y);
                int d = e4h.d(this.y);
                int width = getWidth();
                if (c > 0 || d > 0) {
                    int M = an.M(16.0f) + c;
                    int M2 = an.M(16.0f) + d;
                    i = oo6.a0 ? M2 : M;
                    int width2 = getWidth();
                    if (!oo6.a0) {
                        M = M2;
                    }
                    width = width2 - M;
                } else {
                    i = 0;
                }
                float M3 = (i > 0 || width < getWidth()) ? an.M(8.0f) : 0;
                jw9Var = jw9Var2;
                canvas2 = canvas;
                canvas2.drawRoundRect(i, an.M(7.0f), width, getHeight() - an.M(7.0f), M3, M3, paint);
            } else {
                jw9Var = jw9Var2;
                if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                    if (this.N == null) {
                        nr9 nr9Var = new nr9(this);
                        this.N = nr9Var;
                        nr9Var.a(null, null, null, this.a, 1);
                        e4h.a(this.N, bqdVar);
                    }
                    RectF rectF = an.P;
                    rectF.set(an.M(16.0f), an.M(8.0f), getWidth() - an.M(16.0f), getHeight() - an.M(8.0f));
                    float floor = (float) Math.floor(pwa.U0 / 3.0f);
                    canvas3 = canvas;
                    this.N.c(floor, floor, floor, 1.0f, canvas3, rectF);
                    this.N.f(canvas3, rectF, 1.0f);
                } else {
                    canvas3 = canvas;
                    if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                        if (this.N == null) {
                            nr9 nr9Var2 = new nr9(this);
                            this.N = nr9Var2;
                            nr9Var2.a(null, null, null, this.a, 1);
                            e4h.a(this.N, bqdVar);
                        }
                        if (this.O == null) {
                            Drawable mutate = getContext().getResources().getDrawable(R.drawable.mini_quote).mutate();
                            this.O = mutate;
                            mutate.setColorFilter(new PorterDuffColorFilter(fqd.u0(fqd.xi, bqdVar), PorterDuff.Mode.SRC_IN));
                        }
                        Layout layout = jw9Var.getLayout();
                        float width3 = getWidth();
                        if (layout != null && !TextUtils.isEmpty(layout.getText())) {
                            f4 = 0.0f;
                            for (int i2 = 0; i2 < layout.getLineCount(); i2++) {
                                width3 = Math.min(width3, layout.getLineLeft(i2) + jw9Var.getPaddingLeft() + jw9Var.getLeft() + linearLayout.getLeft());
                                f4 = Math.max(f4, layout.getLineRight(i2) + jw9Var.getPaddingLeft() + jw9Var.getLeft() + linearLayout.getLeft());
                            }
                        } else if (jw9Var.getHint() != null) {
                            float measureText = jw9Var.getPaint().measureText(jw9Var.getHint().toString());
                            width3 = Math.min(width3, ((getWidth() - measureText) / 2.0f) + an.M(2.0f));
                            f4 = Math.max(0.0f, ((getWidth() + measureText) / 2.0f) + an.M(2.0f));
                        } else {
                            f4 = 0.0f;
                        }
                        jw9 jw9Var3 = this.h;
                        if (jw9Var3.getVisibility() == 0) {
                            Layout layout2 = jw9Var3.getLayout();
                            if (layout2 != null && !TextUtils.isEmpty(layout2.getText())) {
                                for (int i3 = 0; i3 < layout2.getLineCount(); i3++) {
                                    width3 = Math.min(width3, layout2.getLineLeft(i3) + jw9Var3.getPaddingLeft() + jw9Var3.getLeft());
                                    f4 = Math.max(f4, layout2.getLineRight(i3) + jw9Var3.getPaddingLeft() + jw9Var3.getLeft());
                                }
                            } else if (jw9Var3.getHint() != null) {
                                float measureText2 = jw9Var3.getPaint().measureText(jw9Var3.getHint().toString());
                                width3 = Math.min(width3, ((getWidth() - measureText2) / 2.0f) + an.M(2.0f));
                                f4 = Math.max(f4, ((getWidth() + measureText2) / 2.0f) + an.M(2.0f));
                            }
                        }
                        if (width3 < f4) {
                            float M4 = width3 - an.M(30.0f);
                            float M5 = an.M(30.0f) + f4;
                            float floor2 = (float) Math.floor(pwa.U0 / 2.0f);
                            int M6 = an.M(8.0f);
                            int height = getHeight() - an.M(8.0f);
                            RectF rectF2 = an.P;
                            f = 2.0f;
                            rectF2.set(M4, M6, M5, height);
                            this.N.c(floor2, floor2, floor2, 1.0f, canvas3, rectF2);
                            canvas2 = canvas3;
                            canvas2.save();
                            int i4 = (int) M4;
                            this.O.setBounds(an.M(8.0f) + i4, an.M(7.0f) + M6, this.O.getIntrinsicWidth() + an.M(8.0f) + i4, this.O.getIntrinsicHeight() + an.M(7.0f) + M6);
                            canvas2.scale(-1.0f, -1.0f, this.O.getBounds().centerX(), this.O.getBounds().centerY());
                            this.O.draw(canvas2);
                            canvas2.restore();
                            canvas2.save();
                            int i5 = (int) M5;
                            this.O.setBounds((i5 - an.M(8.0f)) - this.O.getIntrinsicWidth(), (height - an.M(7.0f)) - this.O.getIntrinsicHeight(), i5 - an.M(8.0f), height - an.M(7.0f));
                            canvas2.scale(1.0f, -1.0f, this.O.getBounds().centerX(), this.O.getBounds().centerY());
                            this.O.draw(canvas2);
                            canvas2.restore();
                            if (this.c0) {
                                float width4 = getWidth();
                                float height2 = getHeight();
                                Layout layout3 = jw9Var.getLayout();
                                if (layout3 != null) {
                                    f2 = 0.0f;
                                    f3 = 0.0f;
                                    for (int i6 = 0; i6 < layout3.getLineCount(); i6++) {
                                        height2 = Math.min(height2, layout3.getLineTop(i6) + jw9Var.getPaddingTop() + getPaddingTop());
                                        width4 = Math.min(width4, layout3.getLineLeft(i6) + jw9Var.getPaddingLeft() + jw9Var.getLeft() + linearLayout.getLeft());
                                        f2 = Math.max(f2, layout3.getLineRight(i6) + jw9Var.getPaddingLeft() + jw9Var.getLeft() + linearLayout.getLeft());
                                        f3 = Math.max(height2, layout3.getLineBottom(i6) + jw9Var.getPaddingTop() + getPaddingTop());
                                    }
                                } else {
                                    f2 = 0.0f;
                                    f3 = 0.0f;
                                }
                                if (width4 < f2 && height2 < f3) {
                                    float M7 = width4 - an.M(4.0f);
                                    paint.setColor(fqd.q1(0.05f, fqd.u0(fqd.A6, bqdVar)));
                                    canvas2.drawRoundRect(M7, height2 - an.M(f), f2 + an.M(4.0f), f3 + an.M(f), an.M(4.0f), an.M(4.0f), paint);
                                }
                            }
                            n2a n2aVar = this.H;
                            textSelectionHelper = n2aVar == null ? ((ey9) n2aVar).a.getTextSelectionHelper() : null;
                            if (textSelectionHelper != null) {
                                ArrayList arrayList = this.r;
                                arrayList.clear();
                                g(arrayList);
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    rod rodVar = (rod) arrayList.get(i7);
                                    canvas2.save();
                                    canvas2.translate(rodVar.getX(), rodVar.getY());
                                    textSelectionHelper.Y(canvas2, this, i7);
                                    canvas2.restore();
                                }
                            }
                            super.dispatchDraw(canvas);
                            if (m()) {
                                return;
                            }
                            if (this.P == null) {
                                this.P = new ik4(this);
                            }
                            TL_iv.pageBlockBlockquote pageblockblockquote = (TL_iv.pageBlockBlockquote) this.y.b;
                            int u0 = fqd.u0(fqd.xi, bqdVar);
                            int M8 = an.M(3.333f);
                            this.P.c(canvas2, this.Q, cz6.z(16.0f, getWidth(), M8), cz6.z(8.0f, getHeight(), M8), u0, pageblockblockquote.collapsed, j());
                            return;
                        }
                    }
                }
                canvas2 = canvas3;
            }
        } else {
            canvas2 = canvas;
            jw9Var = jw9Var2;
        }
        f = 2.0f;
        if (this.c0) {
        }
        n2a n2aVar2 = this.H;
        if (n2aVar2 == null) {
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
                        n2a n2aVar = this.H;
                        if (n2aVar != null) {
                            uy9 uy9Var = ((ey9) n2aVar).a;
                            jx9 jx9Var = uy9Var.U3;
                            if (jx9Var != null) {
                                jx9Var.g();
                            }
                            uy9Var.s3.onContentChanged();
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
            jw9 jw9Var = this.h;
            if (jw9Var.getVisibility() == 0 && (layout = jw9Var.getLayout()) != null && layout.getLineCount() > 0) {
                if (this.P == null) {
                    this.P = new ik4(this);
                }
                int lineCount = layout.getLineCount() - 1;
                int measuredHeight = this.b.getMeasuredHeight() + getPaddingTop();
                float lineRight = layout.getLineRight(lineCount) + jw9Var.getPaddingLeft() + getPaddingLeft();
                float lineTop = layout.getLineTop(lineCount) + jw9Var.getPaddingTop() + measuredHeight;
                float lineBottom = layout.getLineBottom(lineCount) + jw9Var.getPaddingTop() + measuredHeight;
                int M = an.M(3.333f);
                float z = cz6.z(16.0f, i, M);
                this.P.getClass();
                float M2 = z - ((an.M(23.66f) + r6.a) + (an.M(3.333f) << 1));
                this.P.getClass();
                int i3 = i2 - M;
                float M3 = i3 - an.M(17.66f);
                float f = i3;
                boolean z2 = lineRight > M2;
                boolean z3 = lineBottom > M3 && lineTop < f;
                if (z2 && z3) {
                    return (int) Math.ceil(Math.max(0.0f, (((lineBottom + an.M(4.0f)) + r9) + M) - i2));
                }
            }
        }
        return 0;
    }

    public final void f() {
        jn0 jn0Var = this.y;
        if (jn0Var != null) {
            h(jn0Var.b);
        }
        jw9 jw9Var = this.h;
        if (jw9Var.getVisibility() != 0) {
            jw9Var.setVisibility(0);
            requestLayout();
        }
        jw9Var.P();
        jw9Var.setSelection(jw9Var.length());
    }

    @Override // god
    public final void g(ArrayList arrayList) {
        Layout layout;
        jw9 jw9Var = this.f;
        Layout layout2 = jw9Var.getLayout();
        if (layout2 != null) {
            LinearLayout linearLayout = this.b;
            arrayList.add(new s1a(layout2, jw9Var.getPaddingLeft() + jw9Var.getLeft() + linearLayout.getLeft(), jw9Var.getPaddingTop() + jw9Var.getTop() + linearLayout.getTop(), (byte) 1));
        }
        jw9 jw9Var2 = this.h;
        if (jw9Var2.getVisibility() != 0 || (layout = jw9Var2.getLayout()) == null) {
            return;
        }
        arrayList.add(new s1a(layout, jw9Var2.getPaddingLeft() + jw9Var2.getLeft(), jw9Var2.getPaddingTop() + jw9Var2.getTop(), (byte) 2));
    }

    public jw9 getAuthorEditText() {
        return this.h;
    }

    public jw9 getEditText() {
        return this.f;
    }

    public jn0 getRow() {
        return this.y;
    }

    public zu4 getStyleDelegate() {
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
        jn0 jn0Var = this.y;
        return jn0Var != null && (jn0Var.b instanceof TL_iv.pageBlockBlockquote);
    }

    public final void o(boolean z) {
        n2a n2aVar;
        this.f.setHint(getHint());
        if (z || (n2aVar = this.H) == null) {
            return;
        }
        ((ey9) n2aVar).a.s3.q(this, null);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        H();
        jw9 jw9Var = this.h;
        if (jw9Var.getVisibility() == 8) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        LinearLayout linearLayout = this.b;
        linearLayout.layout(paddingLeft, paddingTop, linearLayout.getMeasuredWidth() + paddingLeft, linearLayout.getMeasuredHeight() + paddingTop);
        int measuredHeight = linearLayout.getMeasuredHeight() + paddingTop;
        jw9Var.layout(paddingLeft, measuredHeight, jw9Var.getMeasuredWidth() + paddingLeft, jw9Var.getMeasuredHeight() + measuredHeight);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        F();
        int size = View.MeasureSpec.getSize(i);
        jw9 jw9Var = this.h;
        if (jw9Var.getVisibility() == 8) {
            this.S = 0;
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
            return;
        }
        int max = Math.max(0, (size - getPaddingLeft()) - getPaddingRight());
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30);
        LinearLayout linearLayout = this.b;
        linearLayout.measure(makeMeasureSpec, 0);
        jw9Var.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30), 0);
        int paddingBottom = getPaddingBottom() + jw9Var.getMeasuredHeight() + linearLayout.getMeasuredHeight() + getPaddingTop();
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

    @Override // ypd
    public final void updateColors() {
        try {
            I();
            if (getBackground() instanceof cx9) {
                ((cx9) getBackground()).a(fqd.u0(fqd.X5, this.a));
                invalidate();
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    public final void v() {
        jn0 jn0Var = this.y;
        if (jn0Var == null || !n(jn0Var.b)) {
            return;
        }
        TL_iv.PageBlock pageBlock = this.y.b;
        TL_iv.RichText f = s2a.f(this.h.getText());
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
        ik4 ik4Var = this.P;
        if (ik4Var != null) {
            return drawable == ((hp) ik4Var.e) || drawable == ((di9) ik4Var.f);
        }
        return false;
    }

    public final void w() {
        jn0 jn0Var = this.y;
        if (jn0Var != null) {
            b(jn0Var.b, this.f.getText());
        }
    }
}
