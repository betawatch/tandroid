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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class fv9 extends FrameLayout implements vxb, ewb {
    public cv9 E;
    public boolean F;
    public boolean G;
    public aq9 H;
    public String I;
    public int J;
    public zj9 K;
    public Drawable L;
    public yf4 M;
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
    public final yxb a;
    public final Paint a0;
    public final LinearLayout b;
    public final View c;
    public final w8 d;
    public final pz8 e;
    public final yo9 f;
    public final yo9 h;
    public boolean n;
    public final ArrayList r;
    public LinearLayout s;
    public TextView w;
    public ImageView x;
    public wl0 y;

    public fv9(Context context, yxb yxbVar) {
        super(context);
        this.r = new ArrayList();
        this.N = new RectF();
        this.R = -1;
        this.S = -1;
        final byte b = 1;
        this.a0 = new Paint(1);
        this.a = yxbVar;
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
        linearLayout.addView(w8Var, h3f.o(18, -2));
        pz8 pz8Var = new pz8(context, yxbVar);
        this.e = pz8Var;
        pz8Var.setVisibility(8);
        pz8Var.setOnClickListener(new xu9(this, b2));
        linearLayout.addView(pz8Var, h3f.o(18, -2));
        yo9 yo9Var = new yo9(context, yxbVar);
        this.f = yo9Var;
        yo9Var.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
        yo9Var.setListener(new av9(this));
        yo9Var.setDelegate(new vw3(this) { // from class: yu9
            public final /* synthetic */ fv9 b;

            {
                this.b = this;
            }

            @Override // vw3
            public final void e() {
                byte b3 = b2;
                fv9 fv9Var = this.b;
                switch (b3) {
                    case 0:
                        if (!fv9Var.T && fv9Var.y != null) {
                            fv9Var.K();
                            fv9.b(fv9Var.y.b, fv9Var.f.getText());
                            cv9 cv9Var = fv9Var.E;
                            if (cv9Var != null) {
                                ((tq9) cv9Var).a.d4();
                                break;
                            }
                        }
                        break;
                    default:
                        if (fv9Var.y != null) {
                            fv9Var.v();
                            cv9 cv9Var2 = fv9Var.E;
                            if (cv9Var2 != null) {
                                ((tq9) cv9Var2).a.d4();
                                break;
                            }
                        }
                        break;
                }
            }
        });
        yo9Var.setOnFocusChangeListener(new cu0(this, (byte) 17));
        linearLayout.addView(yo9Var, h3f.l(1.0f, 0, -2));
        addView(linearLayout, h3f.e(-1, -2, 51));
        yo9 yo9Var2 = new yo9(context, yxbVar);
        this.h = yo9Var2;
        yo9Var2.setPadding(bm.M(2.0f), bm.M(2.0f), bm.M(2.0f), bm.M(1.0f));
        yo9Var2.setAllowNewlines(false);
        yo9Var2.setInputType(147457);
        yo9Var2.setListener(new bv9(this));
        yo9Var2.setDelegate(new vw3(this) { // from class: yu9
            public final /* synthetic */ fv9 b;

            {
                this.b = this;
            }

            @Override // vw3
            public final void e() {
                byte b3 = b;
                fv9 fv9Var = this.b;
                switch (b3) {
                    case 0:
                        if (!fv9Var.T && fv9Var.y != null) {
                            fv9Var.K();
                            fv9.b(fv9Var.y.b, fv9Var.f.getText());
                            cv9 cv9Var = fv9Var.E;
                            if (cv9Var != null) {
                                ((tq9) cv9Var).a.d4();
                                break;
                            }
                        }
                        break;
                    default:
                        if (fv9Var.y != null) {
                            fv9Var.v();
                            cv9 cv9Var2 = fv9Var.E;
                            if (cv9Var2 != null) {
                                ((tq9) cv9Var2).a.d4();
                                break;
                            }
                        }
                        break;
                }
            }
        });
        yo9Var2.setVisibility(8);
        addView(yo9Var2, h3f.e(-1, -2, 51));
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
        pageBlock.text = hv9.f(charSequence);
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
                return hi6.M0(wl0Var.p ? 2131753999 : 2131754015, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockHeading2) {
                return hi6.M0(2131754014, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockHeading3) {
                return hi6.M0(2131754013, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockHeading4) {
                return hi6.M0(2131754012, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockHeading5) {
                return hi6.M0(2131754011, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockHeading6) {
                return hi6.M0(2131754010, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                return hi6.M0(2131754004, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                return hi6.M0(2131754001, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                return hi6.M0(2131754001, null);
            }
            if (wl0Var.q) {
                return hi6.M0(2131754000, null);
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

    public static boolean k(yo9 yo9Var, int i, int i2, int i3, int i4) {
        return yo9Var.length() == 0 && i3 >= i && i3 <= yo9Var.getWidth() + i && i4 >= i2 && i4 <= yo9Var.getHeight() + i2;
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

    public static ev9 q(wl0 wl0Var, String str) {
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
            return new ev9(new TL_iv.pageBlockDivider(), 0, 0);
        }
        String lowerCase = trim.toLowerCase();
        if (lowerCase.length() == 3 && lowerCase.charAt(0) == '/' && lowerCase.charAt(1) == 'h' && (charAt = lowerCase.charAt(2)) >= '1' && charAt <= '6') {
            return new ev9(u(charAt - '0'), wl0Var.c, wl0Var.d);
        }
        if (lowerCase.equals("/code") || lowerCase.equals("/pre") || lowerCase.equals("/preformatted")) {
            return new ev9(new TL_iv.pageBlockPreformatted(), 0, 0);
        }
        if (lowerCase.equals("/footer")) {
            return new ev9(new TL_iv.pageBlockFooter(), 0, 0);
        }
        if (lowerCase.equals("/quote") || lowerCase.equals("/blockquote")) {
            TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
            pageblockblockquote.caption = new TL_iv.textEmpty();
            return new ev9(pageblockblockquote, 0, 0);
        }
        if (lowerCase.equals("/pullquote")) {
            TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
            pageblockpullquote.caption = new TL_iv.textEmpty();
            return new ev9(pageblockpullquote, 0, 0);
        }
        if (!lowerCase.equals("/table") && !lowerCase.startsWith("/table ")) {
            return null;
        }
        if (lowerCase.length() > 7) {
            String trim2 = lowerCase.substring(7).trim();
            int indexOf = trim2.indexOf(rv7.E1);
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
                return new ev9(t(i3, i), 0, 0);
            }
        }
        i = 2;
        return new ev9(t(i3, i), 0, 0);
    }

    public static ev9 r(wl0 wl0Var, String str) {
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
            return new ev9(u(i2), wl0Var.c, wl0Var.d);
        }
        if (!z) {
            return null;
        }
        if (wl0Var.c == 0 && length == 2) {
            char charAt2 = str.charAt(0);
            if (charAt2 == '-' || charAt2 == '*' || charAt2 == '+') {
                TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                c(pageblockparagraph, "");
                return new ev9(pageblockparagraph, 1, 0);
            }
            if (charAt2 == '|') {
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                return new ev9(pageblockblockquote, 0, 0);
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
            return new ev9(pageblockparagraph2, 1, 1);
        }
        if (wl0Var.c != 0 || length != 4) {
            return null;
        }
        char charAt4 = str.charAt(0);
        if ((charAt4 == '-' || charAt4 == '*' || charAt4 == '_') && str.charAt(1) == charAt4 && str.charAt(2) == charAt4) {
            return new ev9(new TL_iv.pageBlockDivider(), 0, 0);
        }
        if (charAt4 == '`' && str.charAt(1) == '`' && str.charAt(2) == '`') {
            return new ev9(new TL_iv.pageBlockPreformatted(), 0, 0);
        }
        return null;
    }

    public static ev9 s(boolean z) {
        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
        c(pageblockparagraph, "");
        return new ev9(pageblockparagraph, 1, 0, true, z);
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
                pagetablerow.cells.add(dtb.f());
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

    public static boolean x(yo9 yo9Var, int i, int i2, int i3, int i4) {
        int lineForVertical;
        Layout layout = yo9Var.getLayout();
        if (layout != null && yo9Var.length() != 0) {
            int paddingLeft = i3 - (yo9Var.getPaddingLeft() + i);
            int paddingTop = i4 - (yo9Var.getPaddingTop() + i2);
            if (paddingTop >= 0 && paddingTop < layout.getHeight() && (lineForVertical = layout.getLineForVertical(paddingTop)) >= 0 && lineForVertical < layout.getLineCount()) {
                int M = bm.M(24.0f);
                int max = Math.max(0, (yo9Var.getWidth() - yo9Var.getPaddingLeft()) - yo9Var.getPaddingRight());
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
        return hv9.l(pageBlock.text);
    }

    public static SpannableStringBuilder z(TL_iv.PageBlock pageBlock) {
        if (pageBlock == null) {
            return null;
        }
        return hv9.r(pageBlock.text, pageBlock, true);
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
                aq9 aq9Var = new aq9(this, b);
                this.H = aq9Var;
                postDelayed(aq9Var, 100L);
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

    public final void C(fo9 fo9Var) {
        if (this.E == null || this.y == null || fo9Var == null) {
            return;
        }
        List<String> list = fo9Var.c;
        if (list.isEmpty()) {
            return;
        }
        for (String str : list) {
            int p = p(str);
            if (p != 0) {
                ((tq9) this.E).c(this.y, p);
                return;
            }
            ev9 q = q(this.y, str);
            if (q == null) {
                q = r(this.y, io4.o(str, " "));
            }
            if (q != null) {
                ((tq9) this.E).d(this.y, q.a, q.b, q.c, q.d, q.e);
                return;
            }
        }
    }

    public final void D(Editable editable) {
        wl0 wl0Var = this.y;
        if (wl0Var != null && jr9.F3(wl0Var.b) && ct8.B(editable)) {
            yo9 yo9Var = this.f;
            Paint.FontMetricsInt fontMetricsInt = yo9Var.getPaint().getFontMetricsInt();
            int max = Math.max(1, Math.round((yo9Var.getTextSize() * 0.85f) / 1.2f));
            for (ny3 ny3Var : (ny3[]) editable.getSpans(0, editable.length(), ny3.class)) {
                ny3Var.b = 0.85f;
            }
            for (bn bnVar : (bn[]) editable.getSpans(0, editable.length(), bn.class)) {
                bnVar.replaceFontMetrics(fontMetricsInt);
                bnVar.setSize(max);
            }
        }
    }

    public final void F() {
        cv9 cv9Var;
        wl0 wl0Var = this.y;
        if (wl0Var == null || wl0Var.c <= 0 || (cv9Var = this.E) == null) {
            return;
        }
        int b = ((tq9) cv9Var).b(wl0Var);
        int a = ((tq9) this.E).a(this.y);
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
        yo9 yo9Var = this.f;
        yo9 yo9Var2 = this.h;
        if (wl0Var != null && n(wl0Var.b) && (yo9Var.length() > 0 || yo9Var2.length() > 0)) {
            if (yo9Var2.getVisibility() != 0) {
                yo9Var2.setVisibility(0);
                requestLayout();
                return;
            }
            return;
        }
        if (yo9Var2.getVisibility() != 8) {
            if (yo9Var2.isFocused()) {
                yo9Var.requestFocus();
            }
            yo9Var2.setVisibility(8);
            requestLayout();
        }
    }

    public final void H() {
        int i;
        Layout layout;
        int lineStart;
        yo9 yo9Var = this.f;
        if (yo9Var.getText() != null) {
            Editable text = yo9Var.getText();
            int i2 = -1;
            if (!m() || !((TL_iv.pageBlockBlockquote) this.y.b).collapsed || (layout = yo9Var.getLayout()) == null || layout.getLineCount() <= 3 || (lineStart = layout.getLineStart(3)) >= (i = text.length())) {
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
        yo9 yo9Var = this.h;
        if (yo9Var != null) {
            yo9Var.updateColors();
        }
        int i = cyb.A6;
        yxb yxbVar = this.a;
        this.d.setTextColor(cyb.u0(i, yxbVar));
        if (this.L != null) {
            int u0 = cyb.u0(cyb.xi, yxbVar);
            Drawable drawable = this.L;
            if (drawable != this.U || u0 != this.V) {
                this.U = drawable;
                this.V = u0;
                drawable.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            }
        }
        zj9 zj9Var = this.K;
        if (zj9Var != null) {
            c9f.a(zj9Var, yxbVar);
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
            int i = cyb.c6;
            ezb.R(linearLayout3, cyb.V(cyb.u0(i, this.a), bm.M(3.0f), bm.M(3.0f)), null, ezb.M(i), this.a);
            this.s.setPadding(bm.M(6.0f), bm.M(2.0f), bm.M(2.0f), bm.M(2.0f));
            addView(this.s, h3f.d(-2, -2.0f, 53, 0.0f, -15.0f, -5.0f, 0.0f));
            TextView textView = new TextView(getContext());
            this.w = textView;
            byte b = 1;
            textView.setTextSize(1, 12.0f);
            this.w.setGravity(17);
            this.s.addView(this.w, h3f.t(-2, -2, 16, 0, 0, 0, 0));
            ImageView imageView = new ImageView(getContext());
            this.x = imageView;
            imageView.setImageResource(R.drawable.arrows_select);
            this.s.addView(this.x, h3f.s(16, 16, 16, 0.0f, 0.66f, 0.0f, 0.0f));
            tv8 tv8Var = xm2.a;
            synchronized (tv8Var.a) {
                if (!tv8Var.f) {
                    tv8Var.b.execute(new ov8(tv8Var, (byte) 1));
                }
            }
            this.s.setOnClickListener(new xu9(this, b));
            this.s.setOnLongClickListener(new zu9());
        }
        String str = ((TL_iv.pageBlockPreformatted) pageBlock).language;
        int i2 = cyb.A6;
        cyb.p1(TextUtils.isEmpty(str) ? 0.5f : 0.75f, cyb.u0(i2, this.a));
        azb K = ezb.K(TextUtils.isEmpty(str) ? 0.5f : 0.75f, i2);
        ImageView imageView2 = this.x;
        yxb yxbVar = this.a;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        int i3 = K.a;
        float f = K.d;
        int P = ezb.P(i3, -1, 2, f, yxbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView2.setColorFilter(porterDuffColorFilter);
        ezb.N(imageView2, 5, i3, -1, 2, f, yxbVar, P, porterDuffColorFilter).h = mode;
        ezb.Y(this.w, K, this.a);
        boolean isEmpty = TextUtils.isEmpty(str);
        TextView textView2 = this.w;
        if (isEmpty) {
            textView2.setText(hi6.M0(2131754002, null));
        } else {
            textView2.setText(xa7.b(str));
        }
        this.s.setVisibility(0);
    }

    public final void K() {
        wl0 wl0Var = this.y;
        boolean z = false;
        if (wl0Var != null && wl0Var.d > 0) {
            yo9 yo9Var = this.f;
            if (yo9Var.length() > 0 && (yo9Var.c(0, 1) & 1) != 0) {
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
        pz8 pz8Var = this.e;
        w8 w8Var = this.d;
        View view = this.c;
        if (i3 <= 0) {
            view.setVisibility(8);
            w8Var.setVisibility(8);
            pz8Var.setVisibility(8);
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        layoutParams.width = bm.M(24.0f) * (i3 - 1);
        view.setLayoutParams(layoutParams);
        view.setVisibility(i3 > 1 ? 0 : 8);
        if (wl0Var.e) {
            w8Var.setVisibility(8);
            pz8Var.setVisibility(0);
            ((CheckBoxBase) pz8Var.b).f(-1, wl0Var.f, false);
            return;
        }
        pz8Var.setVisibility(8);
        w8Var.setVisibility(0);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) w8Var.getLayoutParams();
        if (wl0Var.d == 0) {
            e = bm.M(18.0f);
        } else {
            cv9 cv9Var = this.E;
            if (cv9Var != null) {
                TextPaint paint = w8Var.getPaint();
                ArrayList arrayList = ((tq9) cv9Var).a.u3;
                int indexOf = arrayList.indexOf(wl0Var);
                if (indexOf < 0 || (i = wl0Var.c) <= 0 || wl0Var.d <= 0) {
                    e = d37.e(10.0f, (int) Math.ceil(paint.measureText(ps9.k(new StringBuilder(), wl0Var.d, "."))), bm.M(28.0f));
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
                    e = d37.e(10.0f, (int) Math.ceil(f), bm.M(28.0f));
                }
            } else {
                int M = bm.M(28.0f);
                TextPaint paint3 = w8Var.getPaint();
                e = d37.e(10.0f, (int) Math.ceil(paint3.measureText(wl0Var.d + ".")), M);
            }
        }
        if (layoutParams2.width != e) {
            layoutParams2.width = e;
            w8Var.setLayoutParams(layoutParams2);
        }
        w8Var.setText(wl0Var.d == 0 ? "" : ps9.k(new StringBuilder(), wl0Var.d, "."));
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(cyb.xi));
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
    public final void d(wl0 wl0Var, cv9 cv9Var, boolean z) {
        float f;
        float f2;
        wl0 wl0Var2;
        int c;
        boolean z2;
        boolean n;
        SpannableStringBuilder spannableStringBuilder;
        this.y = wl0Var;
        this.E = cv9Var;
        this.F = z;
        this.S = -1;
        this.R = -1;
        TL_iv.PageBlock pageBlock = wl0Var.b;
        yo9 yo9Var = this.f;
        yo9Var.setBlock(pageBlock);
        TL_iv.PageBlock pageBlock2 = wl0Var.b;
        int i = goa.S0;
        yo9Var.setCenterEmptyHint(false);
        yo9Var.setHint(getHint());
        yo9Var.setTextColorKey(cyb.A6);
        yo9Var.setLineSpacing(0.0f, 1.0f);
        if (pageBlock2 instanceof TL_iv.pageBlockPreformatted) {
            f = 8.0f;
            setPadding(bm.M(16.0f), bm.M(31.0f), bm.M(16.0f), bm.M(19.0f));
            yo9Var.setInputType(655505);
            yo9Var.setAllowNewlines(true);
            yo9Var.setSoftEnterNewline(false);
            yo9Var.setGravity(8388659);
            yo9Var.setTextSize(1, i - 1);
            yo9Var.setTypeface(Typeface.MONOSPACE);
            yo9Var.setLineSpacing(yo9Var.getPaint().getFontSpacing() * 0.3f, 1.0f);
            yo9Var.setAccentHint(false);
        } else {
            f = 8.0f;
            if (pageBlock2 instanceof TL_iv.pageBlockBlockquote) {
                yo9Var.setInputType(147457);
                yo9Var.setAllowNewlines(false);
                yo9Var.setSoftEnterNewline(false);
                yo9Var.setGravity(8388659);
                setPadding(bm.M(28.0f), bm.M(16.0f), bm.M(24.0f), bm.M(16.0f));
                yo9Var.setTextSize(1, Math.max(8, i - 2));
                yo9Var.setTypeface(null);
                yo9Var.setAccentHint(true);
            } else {
                if (!(pageBlock2 instanceof TL_iv.pageBlockPullquote)) {
                    yo9Var.setInputType(147457);
                    yo9Var.setAllowNewlines(false);
                    yo9Var.setSoftEnterNewline(false);
                    yo9Var.setGravity(8388659);
                    boolean z3 = pageBlock2 instanceof TL_iv.pageBlockHeading1;
                    boolean z4 = z3 || (pageBlock2 instanceof TL_iv.pageBlockHeading2) || (pageBlock2 instanceof TL_iv.pageBlockHeading3) || (pageBlock2 instanceof TL_iv.pageBlockHeading4) || (pageBlock2 instanceof TL_iv.pageBlockHeading5) || (pageBlock2 instanceof TL_iv.pageBlockHeading6);
                    f2 = 24.0f;
                    setPadding(bm.M(16.0f), bm.M(z4 ? 11.0f : 5.0f), bm.M(16.0f), bm.M(z4 ? 7.0f : 4.66f));
                    wl0 wl0Var3 = this.y;
                    if (wl0Var3 != null && wl0Var3.c > 0) {
                        int M = bm.M(16.0f);
                        cv9 cv9Var2 = this.E;
                        int b = cv9Var2 != null ? ((tq9) cv9Var2).b(this.y) : bm.M(8.0f);
                        int M2 = bm.M(16.0f);
                        cv9 cv9Var3 = this.E;
                        setPadding(M, b, M2, cv9Var3 != null ? ((tq9) cv9Var3).a(this.y) : bm.M(11.0f));
                    }
                    if (z3) {
                        yo9Var.setTextSize(1, i + 3);
                        yo9Var.setTypeface(bm.q1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockHeading2) {
                        yo9Var.setTextSize(1, i + 2);
                        yo9Var.setTypeface(bm.q1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockHeading3) {
                        yo9Var.setTextSize(1, i + 1);
                        yo9Var.setTypeface(bm.q1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockHeading4) {
                        yo9Var.setTextSize(1, i);
                        yo9Var.setTypeface(bm.q1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockHeading5) {
                        yo9Var.setTextSize(1, i - 1);
                        yo9Var.setTypeface(bm.q1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockHeading6) {
                        yo9Var.setTextSize(1, i - 2);
                        yo9Var.setTypeface(bm.q1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockFooter) {
                        yo9Var.setTextSize(1, i - 2);
                        yo9Var.setTypeface(null);
                        yo9Var.setTextColorKey(cyb.Jd);
                    } else {
                        yo9Var.setTextSize(1, (!(pageBlock2 instanceof TL_iv.pageBlockParagraph) || (wl0Var2 = this.y) == null || wl0Var2.k.isEmpty()) ? i : Math.max(8, i - 2));
                        yo9Var.setTypeface(null);
                    }
                    yo9Var.setAccentHint(false);
                    c = c9f.c(wl0Var);
                    int d = c9f.d(wl0Var);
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
                        if (hi6.a0) {
                            setPadding(getPaddingLeft() + c, paddingTop, getPaddingRight() + d, paddingBottom);
                        } else {
                            setPadding(getPaddingLeft() + d, paddingTop, getPaddingRight() + c, paddingBottom);
                        }
                    }
                    a(wl0Var);
                    J(wl0Var.b, false);
                    if (!String.valueOf(yo9Var.getText()).equals(y(wl0Var.b))) {
                        SpannableStringBuilder z5 = z(wl0Var.b);
                        if (jr9.F3(wl0Var.b)) {
                            SpannableString spannableString = new SpannableString(z5);
                            hv9.o(spannableString, 0, spannableString.length(), 1, false, null);
                            hv9.o(spannableString, 0, spannableString.length(), 2, false, null);
                            spannableStringBuilder = spannableString;
                        } else {
                            spannableStringBuilder = z5;
                        }
                        yo9Var.setTextSilently(qy3.n(spannableStringBuilder, yo9Var.getPaint().getFontMetricsInt(), false, null, 0, jr9.F3(wl0Var.b) ? 0.85f : 1.0f, 0));
                        D(yo9Var.getText());
                        yo9Var.f();
                        this.I = null;
                    }
                    D(yo9Var.getText());
                    K();
                    TL_iv.PageBlock pageBlock3 = wl0Var.b;
                    n = n(pageBlock3);
                    yo9 yo9Var2 = this.h;
                    if (n) {
                        yo9Var2.setVisibility(8);
                    } else {
                        g(pageBlock3);
                        yo9Var2.setTextSize(1, Math.max(8, goa.S0 - 2));
                        yo9Var2.setTypeface(bm.q1("fonts/rmedium.ttf"));
                        yo9Var2.setTextColorKey(cyb.xi);
                        yo9Var2.setAccentHint(true);
                        yo9Var2.setHint(hi6.M0(2131754005, null));
                        if (pageBlock3 instanceof TL_iv.pageBlockPullquote) {
                            yo9Var2.setGravity(49);
                        } else {
                            yo9Var2.setGravity(8388659);
                        }
                        if (!String.valueOf(yo9Var2.getText()).equals(hv9.l(h(pageBlock3)))) {
                            yo9Var2.setTextSilently(qy3.m(hv9.r(h(pageBlock3), null, true), yo9Var2.getPaint().getFontMetricsInt(), false, null, 0));
                            yo9Var2.f();
                        }
                        G();
                    }
                    B();
                }
                yo9Var.setInputType(147457);
                yo9Var.setAllowNewlines(false);
                yo9Var.setSoftEnterNewline(true);
                yo9Var.setGravity(49);
                yo9Var.setCenterEmptyHint(true);
                setPadding(bm.M(40.0f), bm.M(16.0f), bm.M(40.0f), bm.M(16.0f));
                yo9Var.setTextSize(1, Math.max(8, i - 2));
                yo9Var.setTypeface(bm.q1("fonts/ritalic.ttf"));
                yo9Var.setAccentHint(true);
            }
        }
        f2 = 24.0f;
        c = c9f.c(wl0Var);
        int d2 = c9f.d(wl0Var);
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
        if (hi6.a0) {
        }
        a(wl0Var);
        J(wl0Var.b, false);
        if (!String.valueOf(yo9Var.getText()).equals(y(wl0Var.b))) {
        }
        D(yo9Var.getText());
        K();
        TL_iv.PageBlock pageBlock32 = wl0Var.b;
        n = n(pageBlock32);
        yo9 yo9Var22 = this.h;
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
        yo9 yo9Var;
        float f;
        fwb textSelectionHelper;
        float f2;
        float f3;
        Canvas canvas3;
        float f4;
        int i;
        wl0 wl0Var = this.y;
        Paint paint = this.a0;
        LinearLayout linearLayout = this.b;
        yxb yxbVar = this.a;
        yo9 yo9Var2 = this.f;
        if (wl0Var != null) {
            TL_iv.PageBlock pageBlock = wl0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                paint.setColor(cyb.u0(cyb.gl, yxbVar));
                int c = c9f.c(this.y);
                int d = c9f.d(this.y);
                int width = getWidth();
                if (c > 0 || d > 0) {
                    int M = bm.M(16.0f) + c;
                    int M2 = bm.M(16.0f) + d;
                    i = hi6.a0 ? M2 : M;
                    int width2 = getWidth();
                    if (!hi6.a0) {
                        M = M2;
                    }
                    width = width2 - M;
                } else {
                    i = 0;
                }
                float M3 = (i > 0 || width < getWidth()) ? bm.M(8.0f) : 0;
                yo9Var = yo9Var2;
                canvas2 = canvas;
                canvas2.drawRoundRect(i, bm.M(7.0f), width, getHeight() - bm.M(7.0f), M3, M3, paint);
            } else {
                yo9Var = yo9Var2;
                if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                    if (this.K == null) {
                        zj9 zj9Var = new zj9(this);
                        this.K = zj9Var;
                        zj9Var.a(null, null, null, this.a, 1);
                        c9f.a(this.K, yxbVar);
                    }
                    RectF rectF = bm.P;
                    rectF.set(bm.M(16.0f), bm.M(8.0f), getWidth() - bm.M(16.0f), getHeight() - bm.M(8.0f));
                    float floor = (float) Math.floor(goa.U0 / 3.0f);
                    canvas3 = canvas;
                    this.K.c(floor, floor, floor, 1.0f, canvas3, rectF);
                    this.K.f(canvas3, rectF, 1.0f);
                } else {
                    canvas3 = canvas;
                    if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                        if (this.K == null) {
                            zj9 zj9Var2 = new zj9(this);
                            this.K = zj9Var2;
                            zj9Var2.a(null, null, null, this.a, 1);
                            c9f.a(this.K, yxbVar);
                        }
                        if (this.L == null) {
                            Drawable mutate = getContext().getResources().getDrawable(R.drawable.mini_quote).mutate();
                            this.L = mutate;
                            mutate.setColorFilter(new PorterDuffColorFilter(cyb.u0(cyb.xi, yxbVar), PorterDuff.Mode.SRC_IN));
                        }
                        Layout layout = yo9Var.getLayout();
                        float width3 = getWidth();
                        if (layout != null && !TextUtils.isEmpty(layout.getText())) {
                            f4 = 0.0f;
                            for (int i2 = 0; i2 < layout.getLineCount(); i2++) {
                                width3 = Math.min(width3, layout.getLineLeft(i2) + yo9Var.getPaddingLeft() + yo9Var.getLeft() + linearLayout.getLeft());
                                f4 = Math.max(f4, layout.getLineRight(i2) + yo9Var.getPaddingLeft() + yo9Var.getLeft() + linearLayout.getLeft());
                            }
                        } else if (yo9Var.getHint() != null) {
                            float measureText = yo9Var.getPaint().measureText(yo9Var.getHint().toString());
                            width3 = Math.min(width3, ((getWidth() - measureText) / 2.0f) + bm.M(2.0f));
                            f4 = Math.max(0.0f, ((getWidth() + measureText) / 2.0f) + bm.M(2.0f));
                        } else {
                            f4 = 0.0f;
                        }
                        yo9 yo9Var3 = this.h;
                        if (yo9Var3.getVisibility() == 0) {
                            Layout layout2 = yo9Var3.getLayout();
                            if (layout2 != null && !TextUtils.isEmpty(layout2.getText())) {
                                for (int i3 = 0; i3 < layout2.getLineCount(); i3++) {
                                    width3 = Math.min(width3, layout2.getLineLeft(i3) + yo9Var3.getPaddingLeft() + yo9Var3.getLeft());
                                    f4 = Math.max(f4, layout2.getLineRight(i3) + yo9Var3.getPaddingLeft() + yo9Var3.getLeft());
                                }
                            } else if (yo9Var3.getHint() != null) {
                                float measureText2 = yo9Var3.getPaint().measureText(yo9Var3.getHint().toString());
                                width3 = Math.min(width3, ((getWidth() - measureText2) / 2.0f) + bm.M(2.0f));
                                f4 = Math.max(f4, ((getWidth() + measureText2) / 2.0f) + bm.M(2.0f));
                            }
                        }
                        if (width3 < f4) {
                            float M4 = width3 - bm.M(30.0f);
                            float M5 = bm.M(30.0f) + f4;
                            float floor2 = (float) Math.floor(goa.U0 / 2.0f);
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
                                Layout layout3 = yo9Var.getLayout();
                                if (layout3 != null) {
                                    f2 = 0.0f;
                                    f3 = 0.0f;
                                    for (int i6 = 0; i6 < layout3.getLineCount(); i6++) {
                                        height2 = Math.min(height2, layout3.getLineTop(i6) + yo9Var.getPaddingTop() + getPaddingTop());
                                        width4 = Math.min(width4, layout3.getLineLeft(i6) + yo9Var.getPaddingLeft() + yo9Var.getLeft() + linearLayout.getLeft());
                                        f2 = Math.max(f2, layout3.getLineRight(i6) + yo9Var.getPaddingLeft() + yo9Var.getLeft() + linearLayout.getLeft());
                                        f3 = Math.max(height2, layout3.getLineBottom(i6) + yo9Var.getPaddingTop() + getPaddingTop());
                                    }
                                } else {
                                    f2 = 0.0f;
                                    f3 = 0.0f;
                                }
                                if (width4 < f2 && height2 < f3) {
                                    float M7 = width4 - bm.M(4.0f);
                                    paint.setColor(cyb.p1(0.05f, cyb.u0(cyb.A6, yxbVar)));
                                    canvas2.drawRoundRect(M7, height2 - bm.M(f), f2 + bm.M(4.0f), f3 + bm.M(f), bm.M(4.0f), bm.M(4.0f), paint);
                                }
                            }
                            cv9 cv9Var = this.E;
                            textSelectionHelper = cv9Var == null ? ((tq9) cv9Var).a.getTextSelectionHelper() : null;
                            if (textSelectionHelper != null) {
                                ArrayList arrayList = this.r;
                                arrayList.clear();
                                j(arrayList);
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    pwb pwbVar = (pwb) arrayList.get(i7);
                                    canvas2.save();
                                    canvas2.translate(pwbVar.getX(), pwbVar.getY());
                                    textSelectionHelper.Y(canvas2, this, i7);
                                    canvas2.restore();
                                }
                            }
                            super.dispatchDraw(canvas);
                            if (m()) {
                                return;
                            }
                            if (this.M == null) {
                                this.M = new yf4(this);
                            }
                            TL_iv.pageBlockBlockquote pageblockblockquote = (TL_iv.pageBlockBlockquote) this.y.b;
                            int u0 = cyb.u0(cyb.xi, yxbVar);
                            int M8 = bm.M(3.333f);
                            this.M.c(canvas2, this.N, d37.x(16.0f, getWidth(), M8), d37.x(8.0f, getHeight(), M8), u0, pageblockblockquote.collapsed, i());
                            return;
                        }
                    }
                }
                canvas2 = canvas3;
            }
        } else {
            canvas2 = canvas;
            yo9Var = yo9Var2;
        }
        f = 2.0f;
        if (this.W) {
        }
        cv9 cv9Var2 = this.E;
        if (cv9Var2 == null) {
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
                        cv9 cv9Var = this.E;
                        if (cv9Var != null) {
                            jr9 jr9Var = ((tq9) cv9Var).a;
                            xp9 xp9Var = jr9Var.S3;
                            if (xp9Var != null) {
                                xp9Var.g();
                            }
                            jr9Var.q3.onContentChanged();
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
            yo9 yo9Var = this.h;
            if (yo9Var.getVisibility() == 0 && (layout = yo9Var.getLayout()) != null && layout.getLineCount() > 0) {
                if (this.M == null) {
                    this.M = new yf4(this);
                }
                int lineCount = layout.getLineCount() - 1;
                int measuredHeight = this.b.getMeasuredHeight() + getPaddingTop();
                float lineRight = layout.getLineRight(lineCount) + yo9Var.getPaddingLeft() + getPaddingLeft();
                float lineTop = layout.getLineTop(lineCount) + yo9Var.getPaddingTop() + measuredHeight;
                float lineBottom = layout.getLineBottom(lineCount) + yo9Var.getPaddingTop() + measuredHeight;
                int M = bm.M(3.333f);
                float x = d37.x(16.0f, i, M);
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
        yo9 yo9Var = this.h;
        if (yo9Var.getVisibility() != 0) {
            yo9Var.setVisibility(0);
            requestLayout();
        }
        yo9Var.P();
        yo9Var.setSelection(yo9Var.length());
    }

    public yo9 getAuthorEditText() {
        return this.h;
    }

    public yo9 getEditText() {
        return this.f;
    }

    public wl0 getRow() {
        return this.y;
    }

    public hq4 getStyleDelegate() {
        return this.f;
    }

    public final boolean i() {
        Layout layout;
        return m() && (layout = this.f.getLayout()) != null && layout.getLineCount() > 3;
    }

    @Override // ewb
    public final void j(ArrayList arrayList) {
        Layout layout;
        yo9 yo9Var = this.f;
        Layout layout2 = yo9Var.getLayout();
        if (layout2 != null) {
            LinearLayout linearLayout = this.b;
            arrayList.add(new hu9(layout2, yo9Var.getPaddingLeft() + yo9Var.getLeft() + linearLayout.getLeft(), yo9Var.getPaddingTop() + yo9Var.getTop() + linearLayout.getTop(), (byte) 1));
        }
        yo9 yo9Var2 = this.h;
        if (yo9Var2.getVisibility() != 0 || (layout = yo9Var2.getLayout()) == null) {
            return;
        }
        arrayList.add(new hu9(layout, yo9Var2.getPaddingLeft() + yo9Var2.getLeft(), yo9Var2.getPaddingTop() + yo9Var2.getTop(), (byte) 2));
    }

    public final boolean l() {
        return this.h.getVisibility() == 0;
    }

    public final boolean m() {
        wl0 wl0Var = this.y;
        return wl0Var != null && (wl0Var.b instanceof TL_iv.pageBlockBlockquote);
    }

    public final void o(boolean z) {
        cv9 cv9Var;
        this.f.setHint(getHint());
        if (z || (cv9Var = this.E) == null) {
            return;
        }
        ((tq9) cv9Var).a.q3.b(this, null);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        H();
        yo9 yo9Var = this.h;
        if (yo9Var.getVisibility() == 8) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        LinearLayout linearLayout = this.b;
        linearLayout.layout(paddingLeft, paddingTop, linearLayout.getMeasuredWidth() + paddingLeft, linearLayout.getMeasuredHeight() + paddingTop);
        int measuredHeight = linearLayout.getMeasuredHeight() + paddingTop;
        yo9Var.layout(paddingLeft, measuredHeight, yo9Var.getMeasuredWidth() + paddingLeft, yo9Var.getMeasuredHeight() + measuredHeight);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        F();
        int size = View.MeasureSpec.getSize(i);
        yo9 yo9Var = this.h;
        if (yo9Var.getVisibility() == 8) {
            this.P = 0;
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
            return;
        }
        int max = Math.max(0, (size - getPaddingLeft()) - getPaddingRight());
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30);
        LinearLayout linearLayout = this.b;
        linearLayout.measure(makeMeasureSpec, 0);
        yo9Var.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30), 0);
        int paddingBottom = getPaddingBottom() + yo9Var.getMeasuredHeight() + linearLayout.getMeasuredHeight() + getPaddingTop();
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

    @Override // vxb
    public final void updateColors() {
        try {
            I();
            if (getBackground() instanceof qp9) {
                ((qp9) getBackground()).a(cyb.u0(cyb.X5, this.a));
                invalidate();
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    public final void v() {
        wl0 wl0Var = this.y;
        if (wl0Var == null || !n(wl0Var.b)) {
            return;
        }
        TL_iv.PageBlock pageBlock = this.y.b;
        TL_iv.RichText f = hv9.f(this.h.getText());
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
        yf4 yf4Var = this.M;
        if (yf4Var != null) {
            return drawable == ((io) yf4Var.e) || drawable == ((qa9) yf4Var.f);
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
