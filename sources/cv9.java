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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class cv9 extends FrameLayout implements oxb, xvb {
    public zu9 E;
    public boolean F;
    public boolean G;
    public wp9 H;
    public String I;
    public int J;
    public wj9 K;
    public Drawable L;
    public wf4 M;
    public final RectF N;
    public boolean O;
    public int P;
    public tl Q;
    public int R;
    public int S;
    public boolean T;
    public Drawable U;
    public int V;
    public boolean W;
    public final rxb a;
    public final Paint a0;
    public final LinearLayout b;
    public final View c;
    public final w8 d;
    public final lz8 e;
    public final vo9 f;
    public final vo9 h;
    public boolean n;
    public final ArrayList r;
    public LinearLayout s;
    public TextView w;
    public ImageView x;
    public wl0 y;

    public cv9(Context context, rxb rxbVar) {
        super(context);
        this.r = new ArrayList();
        this.N = new RectF();
        this.R = -1;
        this.S = -1;
        final byte b = 1;
        this.a0 = new Paint(1);
        this.a = rxbVar;
        setPadding(bm.M(16.0f), bm.M(5.0f), bm.M(16.0f), bm.M(4.66f));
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
        w8Var.setPaddingRelative(bm.M(6.0f), 0, 0, 0);
        w8Var.setSingleLine(true);
        w8Var.setIncludeFontPadding(false);
        w8Var.setTextSize(1, 16.0f);
        linearLayout.addView(w8Var, x2f.o(18, -2));
        lz8 lz8Var = new lz8(context, rxbVar);
        this.e = lz8Var;
        lz8Var.setVisibility(8);
        lz8Var.setOnClickListener(new uu9(this, b2));
        linearLayout.addView(lz8Var, x2f.o(18, -2));
        vo9 vo9Var = new vo9(context, rxbVar);
        this.f = vo9Var;
        vo9Var.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
        vo9Var.setListener(new xu9(this));
        vo9Var.setDelegate(new tw3(this) { // from class: vu9
            public final /* synthetic */ cv9 b;

            {
                this.b = this;
            }

            @Override // tw3
            public final void e() {
                byte b3 = b2;
                cv9 cv9Var = this.b;
                switch (b3) {
                    case 0:
                        if (!cv9Var.T && cv9Var.y != null) {
                            cv9Var.K();
                            cv9.b(cv9Var.y.b, cv9Var.f.getText());
                            zu9 zu9Var = cv9Var.E;
                            if (zu9Var != null) {
                                ((qq9) zu9Var).a.d4();
                                break;
                            }
                        }
                        break;
                    default:
                        if (cv9Var.y != null) {
                            cv9Var.v();
                            zu9 zu9Var2 = cv9Var.E;
                            if (zu9Var2 != null) {
                                ((qq9) zu9Var2).a.d4();
                                break;
                            }
                        }
                        break;
                }
            }
        });
        vo9Var.setOnFocusChangeListener(new cu0(this, (byte) 17));
        linearLayout.addView(vo9Var, x2f.l(1.0f, 0, -2));
        addView(linearLayout, x2f.e(-1, -2, 51));
        vo9 vo9Var2 = new vo9(context, rxbVar);
        this.h = vo9Var2;
        vo9Var2.setPadding(bm.M(2.0f), bm.M(2.0f), bm.M(2.0f), bm.M(1.0f));
        vo9Var2.setAllowNewlines(false);
        vo9Var2.setInputType(147457);
        vo9Var2.setListener(new yu9(this));
        vo9Var2.setDelegate(new tw3(this) { // from class: vu9
            public final /* synthetic */ cv9 b;

            {
                this.b = this;
            }

            @Override // tw3
            public final void e() {
                byte b3 = b;
                cv9 cv9Var = this.b;
                switch (b3) {
                    case 0:
                        if (!cv9Var.T && cv9Var.y != null) {
                            cv9Var.K();
                            cv9.b(cv9Var.y.b, cv9Var.f.getText());
                            zu9 zu9Var = cv9Var.E;
                            if (zu9Var != null) {
                                ((qq9) zu9Var).a.d4();
                                break;
                            }
                        }
                        break;
                    default:
                        if (cv9Var.y != null) {
                            cv9Var.v();
                            zu9 zu9Var2 = cv9Var.E;
                            if (zu9Var2 != null) {
                                ((qq9) zu9Var2).a.d4();
                                break;
                            }
                        }
                        break;
                }
            }
        });
        vo9Var2.setVisibility(8);
        addView(vo9Var2, x2f.e(-1, -2, 51));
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
        pageBlock.text = ev9.f(charSequence);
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
        wl0 wl0Var = this.y;
        if (wl0Var != null) {
            TL_iv.PageBlock pageBlock = wl0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockHeading1) {
                return fi6.M0(wl0Var.p ? 2131753999 : 2131754015, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockHeading2) {
                return fi6.M0(2131754014, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockHeading3) {
                return fi6.M0(2131754013, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockHeading4) {
                return fi6.M0(2131754012, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockHeading5) {
                return fi6.M0(2131754011, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockHeading6) {
                return fi6.M0(2131754010, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                return fi6.M0(2131754004, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                return fi6.M0(2131754001, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                return fi6.M0(2131754001, null);
            }
            if (wl0Var.q) {
                return fi6.M0(2131754000, null);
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

    public static boolean k(vo9 vo9Var, int i, int i2, int i3, int i4) {
        return vo9Var.length() == 0 && i3 >= i && i3 <= vo9Var.getWidth() + i && i4 >= i2 && i4 <= vo9Var.getHeight() + i2;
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

    public static bv9 q(wl0 wl0Var, String str) {
        int i;
        int i2;
        char charAt;
        char charAt2;
        if (str == null || wl0Var == null) {
            return null;
        }
        String trim = str.trim();
        int i3 = 2;
        if (trim.length() == 3 && (((charAt2 = trim.charAt(0)) == '-' || charAt2 == '*' || charAt2 == '_') && trim.charAt(1) == charAt2 && trim.charAt(2) == charAt2)) {
            return new bv9(new TL_iv.pageBlockDivider(), 0, 0);
        }
        String lowerCase = trim.toLowerCase();
        if (lowerCase.length() == 3 && lowerCase.charAt(0) == '/' && lowerCase.charAt(1) == 'h' && (charAt = lowerCase.charAt(2)) >= '1' && charAt <= '6') {
            return new bv9(u(charAt - '0'), wl0Var.c, wl0Var.d);
        }
        if (lowerCase.equals("/code") || lowerCase.equals("/pre") || lowerCase.equals("/preformatted")) {
            return new bv9(new TL_iv.pageBlockPreformatted(), 0, 0);
        }
        if (lowerCase.equals("/footer")) {
            return new bv9(new TL_iv.pageBlockFooter(), 0, 0);
        }
        if (lowerCase.equals("/quote") || lowerCase.equals("/blockquote")) {
            TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
            pageblockblockquote.caption = new TL_iv.textEmpty();
            return new bv9(pageblockblockquote, 0, 0);
        }
        if (lowerCase.equals("/pullquote")) {
            TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
            pageblockpullquote.caption = new TL_iv.textEmpty();
            return new bv9(pageblockpullquote, 0, 0);
        }
        if (!lowerCase.equals("/table") && !lowerCase.startsWith("/table ")) {
            return null;
        }
        if (lowerCase.length() > 7) {
            String trim2 = lowerCase.substring(7).trim();
            int indexOf = trim2.indexOf(ov7.E1);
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
                return new bv9(t(i3, i), 0, 0);
            }
        }
        i = 2;
        return new bv9(t(i3, i), 0, 0);
    }

    public static bv9 r(wl0 wl0Var, String str) {
        int length;
        char charAt;
        if (wl0Var == null || str == null || (length = str.length()) < 2) {
            return null;
        }
        int i = length - 1;
        if (str.charAt(i) != ' ') {
            return null;
        }
        TL_iv.PageBlock pageBlock = wl0Var.b;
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
            return new bv9(u(i2), wl0Var.c, wl0Var.d);
        }
        if (!z) {
            return null;
        }
        if (wl0Var.c == 0 && length == 2) {
            char charAt2 = str.charAt(0);
            if (charAt2 == '-' || charAt2 == '*' || charAt2 == '+') {
                TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                c(pageblockparagraph, "");
                return new bv9(pageblockparagraph, 1, 0);
            }
            if (charAt2 == '|') {
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                return new bv9(pageblockblockquote, 0, 0);
            }
        }
        if (wl0Var.c == 0 && length == 3 && str.charAt(0) == '[' && str.charAt(1) == ']') {
            return s(false);
        }
        if (wl0Var.c == 0 && length == 4 && str.charAt(0) == '[' && str.charAt(2) == ']') {
            char charAt3 = str.charAt(1);
            if (charAt3 == ' ') {
                return s(false);
            }
            if (charAt3 == 'x' || charAt3 == 'X') {
                return s(true);
            }
        }
        if (wl0Var.c == 0 && length == 3 && Character.isDigit(str.charAt(0)) && ((charAt = str.charAt(1)) == '.' || charAt == ')')) {
            TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
            c(pageblockparagraph2, "");
            return new bv9(pageblockparagraph2, 1, 1);
        }
        if (wl0Var.c != 0 || length != 4) {
            return null;
        }
        char charAt4 = str.charAt(0);
        if ((charAt4 == '-' || charAt4 == '*' || charAt4 == '_') && str.charAt(1) == charAt4 && str.charAt(2) == charAt4) {
            return new bv9(new TL_iv.pageBlockDivider(), 0, 0);
        }
        if (charAt4 == '`' && str.charAt(1) == '`' && str.charAt(2) == '`') {
            return new bv9(new TL_iv.pageBlockPreformatted(), 0, 0);
        }
        return null;
    }

    public static bv9 s(boolean z) {
        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
        c(pageblockparagraph, "");
        return new bv9(pageblockparagraph, 1, 0, true, z);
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
                pagetablerow.cells.add(wsb.f());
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

    public static boolean x(vo9 vo9Var, int i, int i2, int i3, int i4) {
        int lineForVertical;
        Layout layout = vo9Var.getLayout();
        if (layout != null && vo9Var.length() != 0) {
            int paddingLeft = i3 - (vo9Var.getPaddingLeft() + i);
            int paddingTop = i4 - (vo9Var.getPaddingTop() + i2);
            if (paddingTop >= 0 && paddingTop < layout.getHeight() && (lineForVertical = layout.getLineForVertical(paddingTop)) >= 0 && lineForVertical < layout.getLineCount()) {
                int M = bm.M(24.0f);
                int max = Math.max(0, (vo9Var.getWidth() - vo9Var.getPaddingLeft()) - vo9Var.getPaddingRight());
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
        return ev9.l(pageBlock.text);
    }

    public static SpannableStringBuilder z(TL_iv.PageBlock pageBlock) {
        if (pageBlock == null) {
            return null;
        }
        return ev9.r(pageBlock.text, pageBlock, true);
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
        wl0 wl0Var = this.y;
        byte b = 1;
        if (wl0Var != null) {
            TL_iv.PageBlock pageBlock = wl0Var.b;
            if ((pageBlock instanceof TL_iv.pageBlockPreformatted) && !TextUtils.isEmpty(((TL_iv.pageBlockPreformatted) pageBlock).language)) {
                wp9 wp9Var = new wp9(this, b);
                this.H = wp9Var;
                postDelayed(wp9Var, 100L);
                return;
            }
        }
        this.J++;
        Editable text = this.f.getText();
        if (text != null) {
            for (qm2 qm2Var : (qm2[]) text.getSpans(0, text.length(), qm2.class)) {
                text.removeSpan(qm2Var);
            }
        }
        this.I = null;
    }

    public final void C(co9 co9Var) {
        if (this.E == null || this.y == null || co9Var == null) {
            return;
        }
        List<String> list = co9Var.c;
        if (list.isEmpty()) {
            return;
        }
        for (String str : list) {
            int p = p(str);
            if (p != 0) {
                ((qq9) this.E).c(this.y, p);
                return;
            }
            bv9 q = q(this.y, str);
            if (q == null) {
                q = r(this.y, go4.o(str, " "));
            }
            if (q != null) {
                ((qq9) this.E).d(this.y, q.a, q.b, q.c, q.d, q.e);
                return;
            }
        }
    }

    public final void D(Editable editable) {
        wl0 wl0Var = this.y;
        if (wl0Var != null && gr9.F3(wl0Var.b) && zs8.B(editable)) {
            vo9 vo9Var = this.f;
            Paint.FontMetricsInt fontMetricsInt = vo9Var.getPaint().getFontMetricsInt();
            int max = Math.max(1, Math.round((vo9Var.getTextSize() * 0.85f) / 1.2f));
            for (ly3 ly3Var : (ly3[]) editable.getSpans(0, editable.length(), ly3.class)) {
                ly3Var.b = 0.85f;
            }
            for (bn bnVar : (bn[]) editable.getSpans(0, editable.length(), bn.class)) {
                bnVar.replaceFontMetrics(fontMetricsInt);
                bnVar.setSize(max);
            }
        }
    }

    public final void F() {
        zu9 zu9Var;
        wl0 wl0Var = this.y;
        if (wl0Var == null || wl0Var.c <= 0 || (zu9Var = this.E) == null) {
            return;
        }
        int b = ((qq9) zu9Var).b(wl0Var);
        int a = ((qq9) this.E).a(this.y);
        wl0 wl0Var2 = this.y;
        if (wl0Var2.n) {
            b = wl0Var2.l <= 0 ? 0 : bm.M(((r0 - 1) << 4) + 10);
        }
        wl0 wl0Var3 = this.y;
        if (wl0Var3.o) {
            a = wl0Var3.m <= 0 ? 0 : bm.M(((r1 - 1) << 4) + 10);
        }
        if (b == getPaddingTop() && a == getPaddingBottom()) {
            return;
        }
        setPadding(getPaddingLeft(), b, getPaddingRight(), a);
    }

    public final void G() {
        wl0 wl0Var = this.y;
        vo9 vo9Var = this.f;
        vo9 vo9Var2 = this.h;
        if (wl0Var != null && n(wl0Var.b) && (vo9Var.length() > 0 || vo9Var2.length() > 0)) {
            if (vo9Var2.getVisibility() != 0) {
                vo9Var2.setVisibility(0);
                requestLayout();
                return;
            }
            return;
        }
        if (vo9Var2.getVisibility() != 8) {
            if (vo9Var2.isFocused()) {
                vo9Var.requestFocus();
            }
            vo9Var2.setVisibility(8);
            requestLayout();
        }
    }

    public final void H() {
        int i;
        Layout layout;
        int lineStart;
        vo9 vo9Var = this.f;
        if (vo9Var.getText() != null) {
            Editable text = vo9Var.getText();
            int i2 = -1;
            if (!m() || !((TL_iv.pageBlockBlockquote) this.y.b).collapsed || (layout = vo9Var.getLayout()) == null || layout.getLineCount() <= 3 || (lineStart = layout.getLineStart(3)) >= (i = text.length())) {
                i = -1;
            } else {
                i2 = lineStart;
            }
            if (i2 == this.R && i == this.S) {
                return;
            }
            this.T = true;
            try {
                tl tlVar = this.Q;
                if (tlVar != null) {
                    text.removeSpan(tlVar);
                }
                if (i2 >= 0) {
                    tl tlVar2 = this.Q;
                    if (tlVar2 == null) {
                        tlVar2 = new tl(this, (byte) 2);
                        this.Q = tlVar2;
                    }
                    text.setSpan(tlVar2, i2, i, 33);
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
        vo9 vo9Var = this.h;
        if (vo9Var != null) {
            vo9Var.updateColors();
        }
        int i = vxb.A6;
        rxb rxbVar = this.a;
        this.d.setTextColor(vxb.u0(i, rxbVar));
        if (this.L != null) {
            int u0 = vxb.u0(vxb.xi, rxbVar);
            Drawable drawable = this.L;
            if (drawable != this.U || u0 != this.V) {
                this.U = drawable;
                this.V = u0;
                drawable.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            }
        }
        wj9 wj9Var = this.K;
        if (wj9Var != null) {
            s8f.a(wj9Var, rxbVar);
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
            bm.E2(linearLayout);
            this.s = null;
        }
        if (this.s == null) {
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            this.s = linearLayout2;
            linearLayout2.setOrientation(0);
            LinearLayout linearLayout3 = this.s;
            int i = vxb.c6;
            xyb.R(linearLayout3, vxb.V(vxb.u0(i, this.a), bm.M(3.0f), bm.M(3.0f)), null, xyb.M(i), this.a);
            this.s.setPadding(bm.M(6.0f), bm.M(2.0f), bm.M(2.0f), bm.M(2.0f));
            addView(this.s, x2f.d(-2, -2.0f, 53, 0.0f, -15.0f, -5.0f, 0.0f));
            TextView textView = new TextView(getContext());
            this.w = textView;
            byte b = 1;
            textView.setTextSize(1, 12.0f);
            this.w.setGravity(17);
            this.s.addView(this.w, x2f.t(-2, -2, 16, 0, 0, 0, 0));
            ImageView imageView = new ImageView(getContext());
            this.x = imageView;
            imageView.setImageResource(R.drawable.arrows_select);
            this.s.addView(this.x, x2f.s(16, 16, 16, 0.0f, 0.66f, 0.0f, 0.0f));
            qv8 qv8Var = xm2.a;
            synchronized (qv8Var.a) {
                if (!qv8Var.f) {
                    qv8Var.b.execute(new lv8(qv8Var, (byte) 1));
                }
            }
            this.s.setOnClickListener(new uu9(this, b));
            this.s.setOnLongClickListener(new wu9());
        }
        String str = ((TL_iv.pageBlockPreformatted) pageBlock).language;
        int i2 = vxb.A6;
        vxb.p1(TextUtils.isEmpty(str) ? 0.5f : 0.75f, vxb.u0(i2, this.a));
        tyb K = xyb.K(TextUtils.isEmpty(str) ? 0.5f : 0.75f, i2);
        ImageView imageView2 = this.x;
        rxb rxbVar = this.a;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        int i3 = K.a;
        float f = K.d;
        int P = xyb.P(i3, -1, 2, f, rxbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView2.setColorFilter(porterDuffColorFilter);
        xyb.N(imageView2, 5, i3, -1, 2, f, rxbVar, P, porterDuffColorFilter).h = mode;
        xyb.Y(this.w, K, this.a);
        boolean isEmpty = TextUtils.isEmpty(str);
        TextView textView2 = this.w;
        if (isEmpty) {
            textView2.setText(fi6.M0(2131754002, null));
        } else {
            textView2.setText(ua7.b(str));
        }
        this.s.setVisibility(0);
    }

    public final void K() {
        wl0 wl0Var = this.y;
        boolean z = false;
        if (wl0Var != null && wl0Var.d > 0) {
            vo9 vo9Var = this.f;
            if (vo9Var.length() > 0 && (vo9Var.c(0, 1) & 1) != 0) {
                z = true;
            }
        }
        this.d.setTypeface(z ? bm.o() : null);
        wl0 wl0Var2 = this.y;
        if (wl0Var2 == null || wl0Var2.d <= 0) {
            return;
        }
        a(wl0Var2);
    }

    public final void a(wl0 wl0Var) {
        int e;
        int i;
        wl0 wl0Var2;
        int i2;
        int i3 = wl0Var.c;
        lz8 lz8Var = this.e;
        w8 w8Var = this.d;
        View view = this.c;
        if (i3 <= 0) {
            view.setVisibility(8);
            w8Var.setVisibility(8);
            lz8Var.setVisibility(8);
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        layoutParams.width = bm.M(24.0f) * (i3 - 1);
        view.setLayoutParams(layoutParams);
        view.setVisibility(i3 > 1 ? 0 : 8);
        if (wl0Var.e) {
            w8Var.setVisibility(8);
            lz8Var.setVisibility(0);
            ((CheckBoxBase) lz8Var.b).f(-1, wl0Var.f, false);
            return;
        }
        lz8Var.setVisibility(8);
        w8Var.setVisibility(0);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) w8Var.getLayoutParams();
        if (wl0Var.d == 0) {
            e = bm.M(18.0f);
        } else {
            zu9 zu9Var = this.E;
            if (zu9Var != null) {
                TextPaint paint = w8Var.getPaint();
                ArrayList arrayList = ((qq9) zu9Var).a.u3;
                int indexOf = arrayList.indexOf(wl0Var);
                if (indexOf < 0 || (i = wl0Var.c) <= 0 || wl0Var.d <= 0) {
                    e = a37.e(10.0f, (int) Math.ceil(paint.measureText(ms9.k(new StringBuilder(), wl0Var.d, "."))), bm.M(28.0f));
                } else {
                    int i4 = indexOf;
                    while (i4 > 0) {
                        wl0 wl0Var3 = (wl0) arrayList.get(i4 - 1);
                        int i5 = wl0Var3.c;
                        if (i5 < i || (i5 == i && wl0Var3.d <= 0)) {
                            break;
                        } else {
                            i4--;
                        }
                    }
                    int i6 = indexOf + 1;
                    while (i6 < arrayList.size() && (i2 = (wl0Var2 = (wl0) arrayList.get(i6)).c) >= i && (i2 != i || wl0Var2.d > 0)) {
                        i6++;
                    }
                    Paint paint2 = new Paint(paint);
                    paint2.setTypeface(bm.o());
                    float f = 0.0f;
                    while (i4 < i6) {
                        wl0 wl0Var4 = (wl0) arrayList.get(i4);
                        if (wl0Var4.c == i && wl0Var4.d > 0) {
                            f = Math.max(f, paint2.measureText(wl0Var4.d + "."));
                        }
                        i4++;
                    }
                    e = a37.e(10.0f, (int) Math.ceil(f), bm.M(28.0f));
                }
            } else {
                int M = bm.M(28.0f);
                TextPaint paint3 = w8Var.getPaint();
                e = a37.e(10.0f, (int) Math.ceil(paint3.measureText(wl0Var.d + ".")), M);
            }
        }
        if (layoutParams2.width != e) {
            layoutParams2.width = e;
            w8Var.setLayoutParams(layoutParams2);
        }
        w8Var.setText(wl0Var.d == 0 ? "" : ms9.k(new StringBuilder(), wl0Var.d, "."));
    }

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(vxb.xi));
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
    public final void d(wl0 wl0Var, zu9 zu9Var, boolean z) {
        float f;
        float f2;
        wl0 wl0Var2;
        int c;
        boolean z2;
        boolean n;
        SpannableStringBuilder spannableStringBuilder;
        this.y = wl0Var;
        this.E = zu9Var;
        this.F = z;
        this.S = -1;
        this.R = -1;
        TL_iv.PageBlock pageBlock = wl0Var.b;
        vo9 vo9Var = this.f;
        vo9Var.setBlock(pageBlock);
        TL_iv.PageBlock pageBlock2 = wl0Var.b;
        int i = doa.S0;
        vo9Var.setCenterEmptyHint(false);
        vo9Var.setHint(getHint());
        vo9Var.setTextColorKey(vxb.A6);
        vo9Var.setLineSpacing(0.0f, 1.0f);
        if (pageBlock2 instanceof TL_iv.pageBlockPreformatted) {
            f = 8.0f;
            setPadding(bm.M(16.0f), bm.M(31.0f), bm.M(16.0f), bm.M(19.0f));
            vo9Var.setInputType(655505);
            vo9Var.setAllowNewlines(true);
            vo9Var.setSoftEnterNewline(false);
            vo9Var.setGravity(8388659);
            vo9Var.setTextSize(1, i - 1);
            vo9Var.setTypeface(Typeface.MONOSPACE);
            vo9Var.setLineSpacing(vo9Var.getPaint().getFontSpacing() * 0.3f, 1.0f);
            vo9Var.setAccentHint(false);
        } else {
            f = 8.0f;
            if (pageBlock2 instanceof TL_iv.pageBlockBlockquote) {
                vo9Var.setInputType(147457);
                vo9Var.setAllowNewlines(false);
                vo9Var.setSoftEnterNewline(false);
                vo9Var.setGravity(8388659);
                setPadding(bm.M(28.0f), bm.M(16.0f), bm.M(24.0f), bm.M(16.0f));
                vo9Var.setTextSize(1, Math.max(8, i - 2));
                vo9Var.setTypeface(null);
                vo9Var.setAccentHint(true);
            } else {
                if (!(pageBlock2 instanceof TL_iv.pageBlockPullquote)) {
                    vo9Var.setInputType(147457);
                    vo9Var.setAllowNewlines(false);
                    vo9Var.setSoftEnterNewline(false);
                    vo9Var.setGravity(8388659);
                    boolean z3 = pageBlock2 instanceof TL_iv.pageBlockHeading1;
                    boolean z4 = z3 || (pageBlock2 instanceof TL_iv.pageBlockHeading2) || (pageBlock2 instanceof TL_iv.pageBlockHeading3) || (pageBlock2 instanceof TL_iv.pageBlockHeading4) || (pageBlock2 instanceof TL_iv.pageBlockHeading5) || (pageBlock2 instanceof TL_iv.pageBlockHeading6);
                    f2 = 24.0f;
                    setPadding(bm.M(16.0f), bm.M(z4 ? 11.0f : 5.0f), bm.M(16.0f), bm.M(z4 ? 7.0f : 4.66f));
                    wl0 wl0Var3 = this.y;
                    if (wl0Var3 != null && wl0Var3.c > 0) {
                        int M = bm.M(16.0f);
                        zu9 zu9Var2 = this.E;
                        int b = zu9Var2 != null ? ((qq9) zu9Var2).b(this.y) : bm.M(8.0f);
                        int M2 = bm.M(16.0f);
                        zu9 zu9Var3 = this.E;
                        setPadding(M, b, M2, zu9Var3 != null ? ((qq9) zu9Var3).a(this.y) : bm.M(11.0f));
                    }
                    if (z3) {
                        vo9Var.setTextSize(1, i + 3);
                        vo9Var.setTypeface(bm.q1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockHeading2) {
                        vo9Var.setTextSize(1, i + 2);
                        vo9Var.setTypeface(bm.q1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockHeading3) {
                        vo9Var.setTextSize(1, i + 1);
                        vo9Var.setTypeface(bm.q1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockHeading4) {
                        vo9Var.setTextSize(1, i);
                        vo9Var.setTypeface(bm.q1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockHeading5) {
                        vo9Var.setTextSize(1, i - 1);
                        vo9Var.setTypeface(bm.q1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockHeading6) {
                        vo9Var.setTextSize(1, i - 2);
                        vo9Var.setTypeface(bm.q1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockFooter) {
                        vo9Var.setTextSize(1, i - 2);
                        vo9Var.setTypeface(null);
                        vo9Var.setTextColorKey(vxb.Jd);
                    } else {
                        vo9Var.setTextSize(1, (!(pageBlock2 instanceof TL_iv.pageBlockParagraph) || (wl0Var2 = this.y) == null || wl0Var2.k.isEmpty()) ? i : Math.max(8, i - 2));
                        vo9Var.setTypeface(null);
                    }
                    vo9Var.setAccentHint(false);
                    c = s8f.c(wl0Var);
                    int d = s8f.d(wl0Var);
                    if (c <= 0 || d > 0) {
                        z2 = wl0Var.b instanceof TL_iv.pageBlockPreformatted;
                        int paddingTop = getPaddingTop();
                        int paddingBottom = getPaddingBottom();
                        if (wl0Var.n) {
                            paddingTop = (wl0Var.l <= 0 ? 0 : bm.M(((r7 - 1) << 4) + 10)) + (z2 ? bm.M(f2) : 0);
                        }
                        if (wl0Var.o) {
                            paddingBottom = wl0Var.m <= 0 ? 0 : bm.M(((r8 - 1) << 4) + 10);
                        }
                        if (z2) {
                            c += bm.M(f);
                            d += bm.M(f);
                        }
                        if (fi6.a0) {
                            setPadding(getPaddingLeft() + c, paddingTop, getPaddingRight() + d, paddingBottom);
                        } else {
                            setPadding(getPaddingLeft() + d, paddingTop, getPaddingRight() + c, paddingBottom);
                        }
                    }
                    a(wl0Var);
                    J(wl0Var.b, false);
                    if (!String.valueOf(vo9Var.getText()).equals(y(wl0Var.b))) {
                        SpannableStringBuilder z5 = z(wl0Var.b);
                        if (gr9.F3(wl0Var.b)) {
                            SpannableString spannableString = new SpannableString(z5);
                            ev9.o(spannableString, 0, spannableString.length(), 1, false, null);
                            ev9.o(spannableString, 0, spannableString.length(), 2, false, null);
                            spannableStringBuilder = spannableString;
                        } else {
                            spannableStringBuilder = z5;
                        }
                        vo9Var.setTextSilently(oy3.n(spannableStringBuilder, vo9Var.getPaint().getFontMetricsInt(), false, null, 0, gr9.F3(wl0Var.b) ? 0.85f : 1.0f, 0));
                        D(vo9Var.getText());
                        vo9Var.f();
                        this.I = null;
                    }
                    D(vo9Var.getText());
                    K();
                    TL_iv.PageBlock pageBlock3 = wl0Var.b;
                    n = n(pageBlock3);
                    vo9 vo9Var2 = this.h;
                    if (n) {
                        vo9Var2.setVisibility(8);
                    } else {
                        g(pageBlock3);
                        vo9Var2.setTextSize(1, Math.max(8, doa.S0 - 2));
                        vo9Var2.setTypeface(bm.q1("fonts/rmedium.ttf"));
                        vo9Var2.setTextColorKey(vxb.xi);
                        vo9Var2.setAccentHint(true);
                        vo9Var2.setHint(fi6.M0(2131754005, null));
                        if (pageBlock3 instanceof TL_iv.pageBlockPullquote) {
                            vo9Var2.setGravity(49);
                        } else {
                            vo9Var2.setGravity(8388659);
                        }
                        if (!String.valueOf(vo9Var2.getText()).equals(ev9.l(h(pageBlock3)))) {
                            vo9Var2.setTextSilently(oy3.m(ev9.r(h(pageBlock3), null, true), vo9Var2.getPaint().getFontMetricsInt(), false, null, 0));
                            vo9Var2.f();
                        }
                        G();
                    }
                    B();
                }
                vo9Var.setInputType(147457);
                vo9Var.setAllowNewlines(false);
                vo9Var.setSoftEnterNewline(true);
                vo9Var.setGravity(49);
                vo9Var.setCenterEmptyHint(true);
                setPadding(bm.M(40.0f), bm.M(16.0f), bm.M(40.0f), bm.M(16.0f));
                vo9Var.setTextSize(1, Math.max(8, i - 2));
                vo9Var.setTypeface(bm.q1("fonts/ritalic.ttf"));
                vo9Var.setAccentHint(true);
            }
        }
        f2 = 24.0f;
        c = s8f.c(wl0Var);
        int d2 = s8f.d(wl0Var);
        if (c <= 0) {
        }
        z2 = wl0Var.b instanceof TL_iv.pageBlockPreformatted;
        int paddingTop2 = getPaddingTop();
        int paddingBottom2 = getPaddingBottom();
        if (wl0Var.n) {
        }
        if (wl0Var.o) {
        }
        if (z2) {
        }
        if (fi6.a0) {
        }
        a(wl0Var);
        J(wl0Var.b, false);
        if (!String.valueOf(vo9Var.getText()).equals(y(wl0Var.b))) {
        }
        D(vo9Var.getText());
        K();
        TL_iv.PageBlock pageBlock32 = wl0Var.b;
        n = n(pageBlock32);
        vo9 vo9Var22 = this.h;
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
        vo9 vo9Var;
        float f;
        yvb textSelectionHelper;
        float f2;
        float f3;
        Canvas canvas3;
        float f4;
        int i;
        wl0 wl0Var = this.y;
        Paint paint = this.a0;
        LinearLayout linearLayout = this.b;
        rxb rxbVar = this.a;
        vo9 vo9Var2 = this.f;
        if (wl0Var != null) {
            TL_iv.PageBlock pageBlock = wl0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                paint.setColor(vxb.u0(vxb.gl, rxbVar));
                int c = s8f.c(this.y);
                int d = s8f.d(this.y);
                int width = getWidth();
                if (c > 0 || d > 0) {
                    int M = bm.M(16.0f) + c;
                    int M2 = bm.M(16.0f) + d;
                    i = fi6.a0 ? M2 : M;
                    int width2 = getWidth();
                    if (!fi6.a0) {
                        M = M2;
                    }
                    width = width2 - M;
                } else {
                    i = 0;
                }
                float M3 = (i > 0 || width < getWidth()) ? bm.M(8.0f) : 0;
                vo9Var = vo9Var2;
                canvas2 = canvas;
                canvas2.drawRoundRect(i, bm.M(7.0f), width, getHeight() - bm.M(7.0f), M3, M3, paint);
            } else {
                vo9Var = vo9Var2;
                if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                    if (this.K == null) {
                        wj9 wj9Var = new wj9(this);
                        this.K = wj9Var;
                        wj9Var.a(null, null, null, this.a, 1);
                        s8f.a(this.K, rxbVar);
                    }
                    RectF rectF = bm.P;
                    rectF.set(bm.M(16.0f), bm.M(8.0f), getWidth() - bm.M(16.0f), getHeight() - bm.M(8.0f));
                    float floor = (float) Math.floor(doa.U0 / 3.0f);
                    canvas3 = canvas;
                    this.K.c(floor, floor, floor, 1.0f, canvas3, rectF);
                    this.K.f(canvas3, rectF, 1.0f);
                } else {
                    canvas3 = canvas;
                    if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                        if (this.K == null) {
                            wj9 wj9Var2 = new wj9(this);
                            this.K = wj9Var2;
                            wj9Var2.a(null, null, null, this.a, 1);
                            s8f.a(this.K, rxbVar);
                        }
                        if (this.L == null) {
                            Drawable mutate = getContext().getResources().getDrawable(R.drawable.mini_quote).mutate();
                            this.L = mutate;
                            mutate.setColorFilter(new PorterDuffColorFilter(vxb.u0(vxb.xi, rxbVar), PorterDuff.Mode.SRC_IN));
                        }
                        Layout layout = vo9Var.getLayout();
                        float width3 = getWidth();
                        if (layout != null && !TextUtils.isEmpty(layout.getText())) {
                            f4 = 0.0f;
                            for (int i2 = 0; i2 < layout.getLineCount(); i2++) {
                                width3 = Math.min(width3, layout.getLineLeft(i2) + vo9Var.getPaddingLeft() + vo9Var.getLeft() + linearLayout.getLeft());
                                f4 = Math.max(f4, layout.getLineRight(i2) + vo9Var.getPaddingLeft() + vo9Var.getLeft() + linearLayout.getLeft());
                            }
                        } else if (vo9Var.getHint() != null) {
                            float measureText = vo9Var.getPaint().measureText(vo9Var.getHint().toString());
                            width3 = Math.min(width3, ((getWidth() - measureText) / 2.0f) + bm.M(2.0f));
                            f4 = Math.max(0.0f, ((getWidth() + measureText) / 2.0f) + bm.M(2.0f));
                        } else {
                            f4 = 0.0f;
                        }
                        vo9 vo9Var3 = this.h;
                        if (vo9Var3.getVisibility() == 0) {
                            Layout layout2 = vo9Var3.getLayout();
                            if (layout2 != null && !TextUtils.isEmpty(layout2.getText())) {
                                for (int i3 = 0; i3 < layout2.getLineCount(); i3++) {
                                    width3 = Math.min(width3, layout2.getLineLeft(i3) + vo9Var3.getPaddingLeft() + vo9Var3.getLeft());
                                    f4 = Math.max(f4, layout2.getLineRight(i3) + vo9Var3.getPaddingLeft() + vo9Var3.getLeft());
                                }
                            } else if (vo9Var3.getHint() != null) {
                                float measureText2 = vo9Var3.getPaint().measureText(vo9Var3.getHint().toString());
                                width3 = Math.min(width3, ((getWidth() - measureText2) / 2.0f) + bm.M(2.0f));
                                f4 = Math.max(f4, ((getWidth() + measureText2) / 2.0f) + bm.M(2.0f));
                            }
                        }
                        if (width3 < f4) {
                            float M4 = width3 - bm.M(30.0f);
                            float M5 = bm.M(30.0f) + f4;
                            float floor2 = (float) Math.floor(doa.U0 / 2.0f);
                            int M6 = bm.M(8.0f);
                            int height = getHeight() - bm.M(8.0f);
                            RectF rectF2 = bm.P;
                            f = 2.0f;
                            rectF2.set(M4, M6, M5, height);
                            this.K.c(floor2, floor2, floor2, 1.0f, canvas3, rectF2);
                            canvas2 = canvas3;
                            canvas2.save();
                            int i4 = (int) M4;
                            this.L.setBounds(bm.M(8.0f) + i4, bm.M(7.0f) + M6, this.L.getIntrinsicWidth() + bm.M(8.0f) + i4, this.L.getIntrinsicHeight() + bm.M(7.0f) + M6);
                            canvas2.scale(-1.0f, -1.0f, this.L.getBounds().centerX(), this.L.getBounds().centerY());
                            this.L.draw(canvas2);
                            canvas2.restore();
                            canvas2.save();
                            int i5 = (int) M5;
                            this.L.setBounds((i5 - bm.M(8.0f)) - this.L.getIntrinsicWidth(), (height - bm.M(7.0f)) - this.L.getIntrinsicHeight(), i5 - bm.M(8.0f), height - bm.M(7.0f));
                            canvas2.scale(1.0f, -1.0f, this.L.getBounds().centerX(), this.L.getBounds().centerY());
                            this.L.draw(canvas2);
                            canvas2.restore();
                            if (this.W) {
                                float width4 = getWidth();
                                float height2 = getHeight();
                                Layout layout3 = vo9Var.getLayout();
                                if (layout3 != null) {
                                    f2 = 0.0f;
                                    f3 = 0.0f;
                                    for (int i6 = 0; i6 < layout3.getLineCount(); i6++) {
                                        height2 = Math.min(height2, layout3.getLineTop(i6) + vo9Var.getPaddingTop() + getPaddingTop());
                                        width4 = Math.min(width4, layout3.getLineLeft(i6) + vo9Var.getPaddingLeft() + vo9Var.getLeft() + linearLayout.getLeft());
                                        f2 = Math.max(f2, layout3.getLineRight(i6) + vo9Var.getPaddingLeft() + vo9Var.getLeft() + linearLayout.getLeft());
                                        f3 = Math.max(height2, layout3.getLineBottom(i6) + vo9Var.getPaddingTop() + getPaddingTop());
                                    }
                                } else {
                                    f2 = 0.0f;
                                    f3 = 0.0f;
                                }
                                if (width4 < f2 && height2 < f3) {
                                    float M7 = width4 - bm.M(4.0f);
                                    paint.setColor(vxb.p1(0.05f, vxb.u0(vxb.A6, rxbVar)));
                                    canvas2.drawRoundRect(M7, height2 - bm.M(f), f2 + bm.M(4.0f), f3 + bm.M(f), bm.M(4.0f), bm.M(4.0f), paint);
                                }
                            }
                            zu9 zu9Var = this.E;
                            textSelectionHelper = zu9Var == null ? ((qq9) zu9Var).a.getTextSelectionHelper() : null;
                            if (textSelectionHelper != null) {
                                ArrayList arrayList = this.r;
                                arrayList.clear();
                                j(arrayList);
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    iwb iwbVar = (iwb) arrayList.get(i7);
                                    canvas2.save();
                                    canvas2.translate(iwbVar.getX(), iwbVar.getY());
                                    textSelectionHelper.Y(canvas2, this, i7);
                                    canvas2.restore();
                                }
                            }
                            super.dispatchDraw(canvas);
                            if (m()) {
                                return;
                            }
                            if (this.M == null) {
                                this.M = new wf4(this);
                            }
                            TL_iv.pageBlockBlockquote pageblockblockquote = (TL_iv.pageBlockBlockquote) this.y.b;
                            int u0 = vxb.u0(vxb.xi, rxbVar);
                            int M8 = bm.M(3.333f);
                            this.M.c(canvas2, this.N, a37.x(16.0f, getWidth(), M8), a37.x(8.0f, getHeight(), M8), u0, pageblockblockquote.collapsed, i());
                            return;
                        }
                    }
                }
                canvas2 = canvas3;
            }
        } else {
            canvas2 = canvas;
            vo9Var = vo9Var2;
        }
        f = 2.0f;
        if (this.W) {
        }
        zu9 zu9Var2 = this.E;
        if (zu9Var2 == null) {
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
                        zu9 zu9Var = this.E;
                        if (zu9Var != null) {
                            gr9 gr9Var = ((qq9) zu9Var).a;
                            tp9 tp9Var = gr9Var.S3;
                            if (tp9Var != null) {
                                tp9Var.g();
                            }
                            gr9Var.q3.onContentChanged();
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
            vo9 vo9Var = this.h;
            if (vo9Var.getVisibility() == 0 && (layout = vo9Var.getLayout()) != null && layout.getLineCount() > 0) {
                if (this.M == null) {
                    this.M = new wf4(this);
                }
                int lineCount = layout.getLineCount() - 1;
                int measuredHeight = this.b.getMeasuredHeight() + getPaddingTop();
                float lineRight = layout.getLineRight(lineCount) + vo9Var.getPaddingLeft() + getPaddingLeft();
                float lineTop = layout.getLineTop(lineCount) + vo9Var.getPaddingTop() + measuredHeight;
                float lineBottom = layout.getLineBottom(lineCount) + vo9Var.getPaddingTop() + measuredHeight;
                int M = bm.M(3.333f);
                float x = a37.x(16.0f, i, M);
                this.M.getClass();
                float M2 = x - ((bm.M(23.66f) + r6.a) + (bm.M(3.333f) << 1));
                this.M.getClass();
                int i3 = i2 - M;
                float M3 = i3 - bm.M(17.66f);
                float f = i3;
                boolean z = lineRight > M2;
                boolean z2 = lineBottom > M3 && lineTop < f;
                if (z && z2) {
                    return (int) Math.ceil(Math.max(0.0f, (((lineBottom + bm.M(4.0f)) + r9) + M) - i2));
                }
            }
        }
        return 0;
    }

    public final void f() {
        wl0 wl0Var = this.y;
        if (wl0Var != null) {
            g(wl0Var.b);
        }
        vo9 vo9Var = this.h;
        if (vo9Var.getVisibility() != 0) {
            vo9Var.setVisibility(0);
            requestLayout();
        }
        vo9Var.P();
        vo9Var.setSelection(vo9Var.length());
    }

    public vo9 getAuthorEditText() {
        return this.h;
    }

    public vo9 getEditText() {
        return this.f;
    }

    public wl0 getRow() {
        return this.y;
    }

    public fq4 getStyleDelegate() {
        return this.f;
    }

    public final boolean i() {
        Layout layout;
        return m() && (layout = this.f.getLayout()) != null && layout.getLineCount() > 3;
    }

    @Override // xvb
    public final void j(ArrayList arrayList) {
        Layout layout;
        vo9 vo9Var = this.f;
        Layout layout2 = vo9Var.getLayout();
        if (layout2 != null) {
            LinearLayout linearLayout = this.b;
            arrayList.add(new eu9(layout2, vo9Var.getPaddingLeft() + vo9Var.getLeft() + linearLayout.getLeft(), vo9Var.getPaddingTop() + vo9Var.getTop() + linearLayout.getTop(), (byte) 1));
        }
        vo9 vo9Var2 = this.h;
        if (vo9Var2.getVisibility() != 0 || (layout = vo9Var2.getLayout()) == null) {
            return;
        }
        arrayList.add(new eu9(layout, vo9Var2.getPaddingLeft() + vo9Var2.getLeft(), vo9Var2.getPaddingTop() + vo9Var2.getTop(), (byte) 2));
    }

    public final boolean l() {
        return this.h.getVisibility() == 0;
    }

    public final boolean m() {
        wl0 wl0Var = this.y;
        return wl0Var != null && (wl0Var.b instanceof TL_iv.pageBlockBlockquote);
    }

    public final void o(boolean z) {
        zu9 zu9Var;
        this.f.setHint(getHint());
        if (z || (zu9Var = this.E) == null) {
            return;
        }
        ((qq9) zu9Var).a.q3.b(this, null);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        H();
        vo9 vo9Var = this.h;
        if (vo9Var.getVisibility() == 8) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        LinearLayout linearLayout = this.b;
        linearLayout.layout(paddingLeft, paddingTop, linearLayout.getMeasuredWidth() + paddingLeft, linearLayout.getMeasuredHeight() + paddingTop);
        int measuredHeight = linearLayout.getMeasuredHeight() + paddingTop;
        vo9Var.layout(paddingLeft, measuredHeight, vo9Var.getMeasuredWidth() + paddingLeft, vo9Var.getMeasuredHeight() + measuredHeight);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        F();
        int size = View.MeasureSpec.getSize(i);
        vo9 vo9Var = this.h;
        if (vo9Var.getVisibility() == 8) {
            this.P = 0;
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
            return;
        }
        int max = Math.max(0, (size - getPaddingLeft()) - getPaddingRight());
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30);
        LinearLayout linearLayout = this.b;
        linearLayout.measure(makeMeasureSpec, 0);
        vo9Var.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30), 0);
        int paddingBottom = getPaddingBottom() + vo9Var.getMeasuredHeight() + linearLayout.getMeasuredHeight() + getPaddingTop();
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

    @Override // oxb
    public final void updateColors() {
        try {
            I();
            if (getBackground() instanceof mp9) {
                ((mp9) getBackground()).a(vxb.u0(vxb.X5, this.a));
                invalidate();
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void v() {
        wl0 wl0Var = this.y;
        if (wl0Var == null || !n(wl0Var.b)) {
            return;
        }
        TL_iv.PageBlock pageBlock = this.y.b;
        TL_iv.RichText f = ev9.f(this.h.getText());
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
        wf4 wf4Var = this.M;
        if (wf4Var != null) {
            return drawable == ((io) wf4Var.e) || drawable == ((na9) wf4Var.f);
        }
        return false;
    }

    public final void w() {
        wl0 wl0Var = this.y;
        if (wl0Var != null) {
            b(wl0Var.b, this.f.getText());
        }
    }
}
