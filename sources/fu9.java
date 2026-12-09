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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class fu9 extends FrameLayout implements fwb, oub {
    public cu9 E;
    public boolean F;
    public boolean G;
    public zo9 H;
    public String I;
    public int J;
    public dj9 K;
    public Drawable L;
    public jf4 M;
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
    public final iwb a;
    public final Paint a0;
    public final LinearLayout b;
    public final View c;
    public final v8 d;
    public final uy8 e;
    public final yn9 f;
    public final yn9 h;
    public boolean n;
    public final ArrayList r;
    public LinearLayout s;
    public TextView w;
    public ImageView x;
    public vl0 y;

    public fu9(Context context, iwb iwbVar) {
        super(context);
        this.r = new ArrayList();
        this.N = new RectF();
        this.R = -1;
        this.S = -1;
        final byte b = 1;
        this.a0 = new Paint(1);
        this.a = iwbVar;
        setPadding(bm.M(16.0f), bm.M(5.0f), bm.M(16.0f), bm.M(4.66f));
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
        v8Var.setPaddingRelative(bm.M(6.0f), 0, 0, 0);
        v8Var.setSingleLine(true);
        v8Var.setIncludeFontPadding(false);
        v8Var.setTextSize(1, 16.0f);
        linearLayout.addView(v8Var, k1f.o(18, -2));
        uy8 uy8Var = new uy8(context, iwbVar);
        this.e = uy8Var;
        uy8Var.setVisibility(8);
        uy8Var.setOnClickListener(new wt9(this, b2));
        linearLayout.addView(uy8Var, k1f.o(18, -2));
        yn9 yn9Var = new yn9(context, iwbVar);
        this.f = yn9Var;
        yn9Var.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
        yn9Var.setListener(new au9(this));
        yn9Var.setDelegate(new hw3(this) { // from class: xt9
            public final /* synthetic */ fu9 b;

            {
                this.b = this;
            }

            @Override // hw3
            public final void o() {
                byte b3 = b2;
                fu9 fu9Var = this.b;
                switch (b3) {
                    case 0:
                        if (!fu9Var.T && fu9Var.y != null) {
                            fu9Var.K();
                            fu9.b(fu9Var.y.b, fu9Var.f.getText());
                            cu9 cu9Var = fu9Var.E;
                            if (cu9Var != null) {
                                ((tp9) cu9Var).a.d4();
                                break;
                            }
                        }
                        break;
                    default:
                        if (fu9Var.y != null) {
                            fu9Var.v();
                            cu9 cu9Var2 = fu9Var.E;
                            if (cu9Var2 != null) {
                                ((tp9) cu9Var2).a.d4();
                                break;
                            }
                        }
                        break;
                }
            }
        });
        yn9Var.setOnFocusChangeListener(new cu0(this, (byte) 17));
        linearLayout.addView(yn9Var, k1f.l(1.0f, 0, -2));
        addView(linearLayout, k1f.e(-1, -2, 51));
        yn9 yn9Var2 = new yn9(context, iwbVar);
        this.h = yn9Var2;
        yn9Var2.setPadding(bm.M(2.0f), bm.M(2.0f), bm.M(2.0f), bm.M(1.0f));
        yn9Var2.setAllowNewlines(false);
        yn9Var2.setInputType(147457);
        yn9Var2.setListener(new bu9(this));
        yn9Var2.setDelegate(new hw3(this) { // from class: xt9
            public final /* synthetic */ fu9 b;

            {
                this.b = this;
            }

            @Override // hw3
            public final void o() {
                byte b3 = b;
                fu9 fu9Var = this.b;
                switch (b3) {
                    case 0:
                        if (!fu9Var.T && fu9Var.y != null) {
                            fu9Var.K();
                            fu9.b(fu9Var.y.b, fu9Var.f.getText());
                            cu9 cu9Var = fu9Var.E;
                            if (cu9Var != null) {
                                ((tp9) cu9Var).a.d4();
                                break;
                            }
                        }
                        break;
                    default:
                        if (fu9Var.y != null) {
                            fu9Var.v();
                            cu9 cu9Var2 = fu9Var.E;
                            if (cu9Var2 != null) {
                                ((tp9) cu9Var2).a.d4();
                                break;
                            }
                        }
                        break;
                }
            }
        });
        yn9Var2.setVisibility(8);
        addView(yn9Var2, k1f.e(-1, -2, 51));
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
        pageBlock.text = hu9.f(charSequence);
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
        vl0 vl0Var = this.y;
        if (vl0Var != null) {
            TL_iv.PageBlock pageBlock = vl0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockHeading1) {
                return kh6.M0(vl0Var.p ? 2131753999 : 2131754015, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockHeading2) {
                return kh6.M0(2131754014, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockHeading3) {
                return kh6.M0(2131754013, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockHeading4) {
                return kh6.M0(2131754012, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockHeading5) {
                return kh6.M0(2131754011, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockHeading6) {
                return kh6.M0(2131754010, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                return kh6.M0(2131754004, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                return kh6.M0(2131754001, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                return kh6.M0(2131754001, null);
            }
            if (vl0Var.q) {
                return kh6.M0(2131754000, null);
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

    public static boolean k(yn9 yn9Var, int i, int i2, int i3, int i4) {
        return yn9Var.length() == 0 && i3 >= i && i3 <= yn9Var.getWidth() + i && i4 >= i2 && i4 <= yn9Var.getHeight() + i2;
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

    public static eu9 q(vl0 vl0Var, String str) {
        int i;
        int i2;
        char charAt;
        char charAt2;
        if (str == null || vl0Var == null) {
            return null;
        }
        String trim = str.trim();
        int i3 = 2;
        if (trim.length() == 3 && (((charAt2 = trim.charAt(0)) == '-' || charAt2 == '*' || charAt2 == '_') && trim.charAt(1) == charAt2 && trim.charAt(2) == charAt2)) {
            return new eu9(new TL_iv.pageBlockDivider(), 0, 0);
        }
        String lowerCase = trim.toLowerCase();
        if (lowerCase.length() == 3 && lowerCase.charAt(0) == '/' && lowerCase.charAt(1) == 'h' && (charAt = lowerCase.charAt(2)) >= '1' && charAt <= '6') {
            return new eu9(u(charAt - '0'), vl0Var.c, vl0Var.d);
        }
        if (lowerCase.equals("/code") || lowerCase.equals("/pre") || lowerCase.equals("/preformatted")) {
            return new eu9(new TL_iv.pageBlockPreformatted(), 0, 0);
        }
        if (lowerCase.equals("/footer")) {
            return new eu9(new TL_iv.pageBlockFooter(), 0, 0);
        }
        if (lowerCase.equals("/quote") || lowerCase.equals("/blockquote")) {
            TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
            pageblockblockquote.caption = new TL_iv.textEmpty();
            return new eu9(pageblockblockquote, 0, 0);
        }
        if (lowerCase.equals("/pullquote")) {
            TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
            pageblockpullquote.caption = new TL_iv.textEmpty();
            return new eu9(pageblockpullquote, 0, 0);
        }
        if (!lowerCase.equals("/table") && !lowerCase.startsWith("/table ")) {
            return null;
        }
        if (lowerCase.length() > 7) {
            String trim2 = lowerCase.substring(7).trim();
            int indexOf = trim2.indexOf(dv7.E1);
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
                return new eu9(t(i3, i), 0, 0);
            }
        }
        i = 2;
        return new eu9(t(i3, i), 0, 0);
    }

    public static eu9 r(vl0 vl0Var, String str) {
        int length;
        char charAt;
        if (vl0Var == null || str == null || (length = str.length()) < 2) {
            return null;
        }
        int i = length - 1;
        if (str.charAt(i) != ' ') {
            return null;
        }
        TL_iv.PageBlock pageBlock = vl0Var.b;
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
            return new eu9(u(i2), vl0Var.c, vl0Var.d);
        }
        if (!z) {
            return null;
        }
        if (vl0Var.c == 0 && length == 2) {
            char charAt2 = str.charAt(0);
            if (charAt2 == '-' || charAt2 == '*' || charAt2 == '+') {
                TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                c(pageblockparagraph, "");
                return new eu9(pageblockparagraph, 1, 0);
            }
            if (charAt2 == '|') {
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                return new eu9(pageblockblockquote, 0, 0);
            }
        }
        if (vl0Var.c == 0 && length == 3 && str.charAt(0) == '[' && str.charAt(1) == ']') {
            return s(false);
        }
        if (vl0Var.c == 0 && length == 4 && str.charAt(0) == '[' && str.charAt(2) == ']') {
            char charAt3 = str.charAt(1);
            if (charAt3 == ' ') {
                return s(false);
            }
            if (charAt3 == 'x' || charAt3 == 'X') {
                return s(true);
            }
        }
        if (vl0Var.c == 0 && length == 3 && Character.isDigit(str.charAt(0)) && ((charAt = str.charAt(1)) == '.' || charAt == ')')) {
            TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
            c(pageblockparagraph2, "");
            return new eu9(pageblockparagraph2, 1, 1);
        }
        if (vl0Var.c != 0 || length != 4) {
            return null;
        }
        char charAt4 = str.charAt(0);
        if ((charAt4 == '-' || charAt4 == '*' || charAt4 == '_') && str.charAt(1) == charAt4 && str.charAt(2) == charAt4) {
            return new eu9(new TL_iv.pageBlockDivider(), 0, 0);
        }
        if (charAt4 == '`' && str.charAt(1) == '`' && str.charAt(2) == '`') {
            return new eu9(new TL_iv.pageBlockPreformatted(), 0, 0);
        }
        return null;
    }

    public static eu9 s(boolean z) {
        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
        c(pageblockparagraph, "");
        return new eu9(pageblockparagraph, 1, 0, true, z);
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
                pagetablerow.cells.add(orb.f());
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

    public static boolean x(yn9 yn9Var, int i, int i2, int i3, int i4) {
        int lineForVertical;
        Layout layout = yn9Var.getLayout();
        if (layout != null && yn9Var.length() != 0) {
            int paddingLeft = i3 - (yn9Var.getPaddingLeft() + i);
            int paddingTop = i4 - (yn9Var.getPaddingTop() + i2);
            if (paddingTop >= 0 && paddingTop < layout.getHeight() && (lineForVertical = layout.getLineForVertical(paddingTop)) >= 0 && lineForVertical < layout.getLineCount()) {
                int M = bm.M(24.0f);
                int max = Math.max(0, (yn9Var.getWidth() - yn9Var.getPaddingLeft()) - yn9Var.getPaddingRight());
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
        return hu9.l(pageBlock.text);
    }

    public static SpannableStringBuilder z(TL_iv.PageBlock pageBlock) {
        if (pageBlock == null) {
            return null;
        }
        return hu9.r(pageBlock.text, pageBlock, true);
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
        vl0 vl0Var = this.y;
        byte b = 1;
        if (vl0Var != null) {
            TL_iv.PageBlock pageBlock = vl0Var.b;
            if ((pageBlock instanceof TL_iv.pageBlockPreformatted) && !TextUtils.isEmpty(((TL_iv.pageBlockPreformatted) pageBlock).language)) {
                zo9 zo9Var = new zo9(this, b);
                this.H = zo9Var;
                postDelayed(zo9Var, 100L);
                return;
            }
        }
        this.J++;
        Editable text = this.f.getText();
        if (text != null) {
            for (em2 em2Var : (em2[]) text.getSpans(0, text.length(), em2.class)) {
                text.removeSpan(em2Var);
            }
        }
        this.I = null;
    }

    public final void C(gn9 gn9Var) {
        if (this.E == null || this.y == null || gn9Var == null) {
            return;
        }
        List<String> list = gn9Var.c;
        if (list.isEmpty()) {
            return;
        }
        for (String str : list) {
            int p = p(str);
            if (p != 0) {
                ((tp9) this.E).c(this.y, p);
                return;
            }
            eu9 q = q(this.y, str);
            if (q == null) {
                q = r(this.y, bh4.o(str, " "));
            }
            if (q != null) {
                ((tp9) this.E).d(this.y, q.a, q.b, q.c, q.d, q.e);
                return;
            }
        }
    }

    public final void D(Editable editable) {
        vl0 vl0Var = this.y;
        if (vl0Var != null && jq9.F3(vl0Var.b) && js8.A(editable)) {
            yn9 yn9Var = this.f;
            Paint.FontMetricsInt fontMetricsInt = yn9Var.getPaint().getFontMetricsInt();
            int max = Math.max(1, Math.round((yn9Var.getTextSize() * 0.85f) / 1.2f));
            for (ay3 ay3Var : (ay3[]) editable.getSpans(0, editable.length(), ay3.class)) {
                ay3Var.b = 0.85f;
            }
            for (bn bnVar : (bn[]) editable.getSpans(0, editable.length(), bn.class)) {
                bnVar.replaceFontMetrics(fontMetricsInt);
                bnVar.setSize(max);
            }
        }
    }

    public final void F() {
        cu9 cu9Var;
        vl0 vl0Var = this.y;
        if (vl0Var == null || vl0Var.c <= 0 || (cu9Var = this.E) == null) {
            return;
        }
        int b = ((tp9) cu9Var).b(vl0Var);
        int a = ((tp9) this.E).a(this.y);
        vl0 vl0Var2 = this.y;
        if (vl0Var2.n) {
            b = vl0Var2.l <= 0 ? 0 : bm.M(((r0 - 1) << 4) + 10);
        }
        vl0 vl0Var3 = this.y;
        if (vl0Var3.o) {
            a = vl0Var3.m <= 0 ? 0 : bm.M(((r1 - 1) << 4) + 10);
        }
        if (b == getPaddingTop() && a == getPaddingBottom()) {
            return;
        }
        setPadding(getPaddingLeft(), b, getPaddingRight(), a);
    }

    public final void G() {
        vl0 vl0Var = this.y;
        yn9 yn9Var = this.f;
        yn9 yn9Var2 = this.h;
        if (vl0Var != null && n(vl0Var.b) && (yn9Var.length() > 0 || yn9Var2.length() > 0)) {
            if (yn9Var2.getVisibility() != 0) {
                yn9Var2.setVisibility(0);
                requestLayout();
                return;
            }
            return;
        }
        if (yn9Var2.getVisibility() != 8) {
            if (yn9Var2.isFocused()) {
                yn9Var.requestFocus();
            }
            yn9Var2.setVisibility(8);
            requestLayout();
        }
    }

    public final void H() {
        int i;
        Layout layout;
        int lineStart;
        yn9 yn9Var = this.f;
        if (yn9Var.getText() != null) {
            Editable text = yn9Var.getText();
            int i2 = -1;
            if (!m() || !((TL_iv.pageBlockBlockquote) this.y.b).collapsed || (layout = yn9Var.getLayout()) == null || layout.getLineCount() <= 3 || (lineStart = layout.getLineStart(3)) >= (i = text.length())) {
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
        yn9 yn9Var = this.h;
        if (yn9Var != null) {
            yn9Var.updateColors();
        }
        int i = nwb.G6;
        iwb iwbVar = this.a;
        this.d.setTextColor(nwb.w0(i, iwbVar));
        if (this.L != null) {
            int w0 = nwb.w0(nwb.Di, iwbVar);
            Drawable drawable = this.L;
            if (drawable != this.U || w0 != this.V) {
                this.U = drawable;
                this.V = w0;
                drawable.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
            }
        }
        dj9 dj9Var = this.K;
        if (dj9Var != null) {
            g7f.a(dj9Var, iwbVar);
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
            int i = nwb.i6;
            lxb.R(linearLayout3, nwb.Y(nwb.w0(i, this.a), bm.M(3.0f), bm.M(3.0f)), null, lxb.M(i), this.a);
            this.s.setPadding(bm.M(6.0f), bm.M(2.0f), bm.M(2.0f), bm.M(2.0f));
            addView(this.s, k1f.d(-2, -2.0f, 53, 0.0f, -15.0f, -5.0f, 0.0f));
            TextView textView = new TextView(getContext());
            this.w = textView;
            byte b = 1;
            textView.setTextSize(1, 12.0f);
            this.w.setGravity(17);
            this.s.addView(this.w, k1f.t(-2, -2, 16, 0, 0, 0, 0));
            ImageView imageView = new ImageView(getContext());
            this.x = imageView;
            imageView.setImageResource(R.drawable.arrows_select);
            this.s.addView(this.x, k1f.s(16, 16, 16, 0.0f, 0.66f, 0.0f, 0.0f));
            zu8 zu8Var = lm2.a;
            synchronized (zu8Var.a) {
                if (!zu8Var.f) {
                    zu8Var.b.execute(new uu8(zu8Var, (byte) 1));
                }
            }
            this.s.setOnClickListener(new wt9(this, b));
            this.s.setOnLongClickListener(new yt9());
        }
        String str = ((TL_iv.pageBlockPreformatted) pageBlock).language;
        int i2 = nwb.G6;
        nwb.r1(TextUtils.isEmpty(str) ? 0.5f : 0.75f, nwb.w0(i2, this.a));
        hxb K = lxb.K(TextUtils.isEmpty(str) ? 0.5f : 0.75f, i2);
        ImageView imageView2 = this.x;
        iwb iwbVar = this.a;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        int i3 = K.a;
        float f = K.d;
        int P = lxb.P(i3, -1, 2, f, iwbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView2.setColorFilter(porterDuffColorFilter);
        lxb.N(imageView2, 5, i3, -1, 2, f, iwbVar, P, porterDuffColorFilter).h = mode;
        lxb.Y(this.w, K, this.a);
        boolean isEmpty = TextUtils.isEmpty(str);
        TextView textView2 = this.w;
        if (isEmpty) {
            textView2.setText(kh6.M0(2131754002, null));
        } else {
            textView2.setText(ma7.b(str));
        }
        this.s.setVisibility(0);
    }

    public final void K() {
        vl0 vl0Var = this.y;
        boolean z = false;
        if (vl0Var != null && vl0Var.d > 0) {
            yn9 yn9Var = this.f;
            if (yn9Var.length() > 0 && (yn9Var.c(0, 1) & 1) != 0) {
                z = true;
            }
        }
        this.d.setTypeface(z ? bm.o() : null);
        vl0 vl0Var2 = this.y;
        if (vl0Var2 == null || vl0Var2.d <= 0) {
            return;
        }
        a(vl0Var2);
    }

    public final void a(vl0 vl0Var) {
        int e;
        int i;
        vl0 vl0Var2;
        int i2;
        int i3 = vl0Var.c;
        uy8 uy8Var = this.e;
        v8 v8Var = this.d;
        View view = this.c;
        if (i3 <= 0) {
            view.setVisibility(8);
            v8Var.setVisibility(8);
            uy8Var.setVisibility(8);
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        layoutParams.width = bm.M(24.0f) * (i3 - 1);
        view.setLayoutParams(layoutParams);
        view.setVisibility(i3 > 1 ? 0 : 8);
        if (vl0Var.e) {
            v8Var.setVisibility(8);
            uy8Var.setVisibility(0);
            ((CheckBoxBase) uy8Var.b).f(-1, vl0Var.f, false);
            return;
        }
        uy8Var.setVisibility(8);
        v8Var.setVisibility(0);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) v8Var.getLayoutParams();
        if (vl0Var.d == 0) {
            e = bm.M(18.0f);
        } else {
            cu9 cu9Var = this.E;
            if (cu9Var != null) {
                TextPaint paint = v8Var.getPaint();
                ArrayList arrayList = ((tp9) cu9Var).a.u3;
                int indexOf = arrayList.indexOf(vl0Var);
                if (indexOf < 0 || (i = vl0Var.c) <= 0 || vl0Var.d <= 0) {
                    e = j07.e(10.0f, (int) Math.ceil(paint.measureText(op9.l(new StringBuilder(), vl0Var.d, "."))), bm.M(28.0f));
                } else {
                    int i4 = indexOf;
                    while (i4 > 0) {
                        vl0 vl0Var3 = (vl0) arrayList.get(i4 - 1);
                        int i5 = vl0Var3.c;
                        if (i5 < i || (i5 == i && vl0Var3.d <= 0)) {
                            break;
                        } else {
                            i4--;
                        }
                    }
                    int i6 = indexOf + 1;
                    while (i6 < arrayList.size() && (i2 = (vl0Var2 = (vl0) arrayList.get(i6)).c) >= i && (i2 != i || vl0Var2.d > 0)) {
                        i6++;
                    }
                    Paint paint2 = new Paint(paint);
                    paint2.setTypeface(bm.o());
                    float f = 0.0f;
                    while (i4 < i6) {
                        vl0 vl0Var4 = (vl0) arrayList.get(i4);
                        if (vl0Var4.c == i && vl0Var4.d > 0) {
                            f = Math.max(f, paint2.measureText(vl0Var4.d + "."));
                        }
                        i4++;
                    }
                    e = j07.e(10.0f, (int) Math.ceil(f), bm.M(28.0f));
                }
            } else {
                int M = bm.M(28.0f);
                TextPaint paint3 = v8Var.getPaint();
                e = j07.e(10.0f, (int) Math.ceil(paint3.measureText(vl0Var.d + ".")), M);
            }
        }
        if (layoutParams2.width != e) {
            layoutParams2.width = e;
            v8Var.setLayoutParams(layoutParams2);
        }
        v8Var.setText(vl0Var.d == 0 ? "" : op9.l(new StringBuilder(), vl0Var.d, "."));
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.Di));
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
    public final void d(vl0 vl0Var, cu9 cu9Var, boolean z) {
        float f;
        float f2;
        vl0 vl0Var2;
        int c;
        boolean z2;
        boolean n;
        SpannableStringBuilder spannableStringBuilder;
        this.y = vl0Var;
        this.E = cu9Var;
        this.F = z;
        this.S = -1;
        this.R = -1;
        TL_iv.PageBlock pageBlock = vl0Var.b;
        yn9 yn9Var = this.f;
        yn9Var.setBlock(pageBlock);
        TL_iv.PageBlock pageBlock2 = vl0Var.b;
        int i = bna.R0;
        yn9Var.setCenterEmptyHint(false);
        yn9Var.setHint(getHint());
        yn9Var.setTextColorKey(nwb.G6);
        yn9Var.setLineSpacing(0.0f, 1.0f);
        if (pageBlock2 instanceof TL_iv.pageBlockPreformatted) {
            f = 8.0f;
            setPadding(bm.M(16.0f), bm.M(31.0f), bm.M(16.0f), bm.M(19.0f));
            yn9Var.setInputType(655505);
            yn9Var.setAllowNewlines(true);
            yn9Var.setSoftEnterNewline(false);
            yn9Var.setGravity(8388659);
            yn9Var.setTextSize(1, i - 1);
            yn9Var.setTypeface(Typeface.MONOSPACE);
            yn9Var.setLineSpacing(yn9Var.getPaint().getFontSpacing() * 0.3f, 1.0f);
            yn9Var.setAccentHint(false);
        } else {
            f = 8.0f;
            if (pageBlock2 instanceof TL_iv.pageBlockBlockquote) {
                yn9Var.setInputType(147457);
                yn9Var.setAllowNewlines(false);
                yn9Var.setSoftEnterNewline(false);
                yn9Var.setGravity(8388659);
                setPadding(bm.M(28.0f), bm.M(16.0f), bm.M(24.0f), bm.M(16.0f));
                yn9Var.setTextSize(1, Math.max(8, i - 2));
                yn9Var.setTypeface(null);
                yn9Var.setAccentHint(true);
            } else {
                if (!(pageBlock2 instanceof TL_iv.pageBlockPullquote)) {
                    yn9Var.setInputType(147457);
                    yn9Var.setAllowNewlines(false);
                    yn9Var.setSoftEnterNewline(false);
                    yn9Var.setGravity(8388659);
                    boolean z3 = pageBlock2 instanceof TL_iv.pageBlockHeading1;
                    boolean z4 = z3 || (pageBlock2 instanceof TL_iv.pageBlockHeading2) || (pageBlock2 instanceof TL_iv.pageBlockHeading3) || (pageBlock2 instanceof TL_iv.pageBlockHeading4) || (pageBlock2 instanceof TL_iv.pageBlockHeading5) || (pageBlock2 instanceof TL_iv.pageBlockHeading6);
                    f2 = 24.0f;
                    setPadding(bm.M(16.0f), bm.M(z4 ? 11.0f : 5.0f), bm.M(16.0f), bm.M(z4 ? 7.0f : 4.66f));
                    vl0 vl0Var3 = this.y;
                    if (vl0Var3 != null && vl0Var3.c > 0) {
                        int M = bm.M(16.0f);
                        cu9 cu9Var2 = this.E;
                        int b = cu9Var2 != null ? ((tp9) cu9Var2).b(this.y) : bm.M(8.0f);
                        int M2 = bm.M(16.0f);
                        cu9 cu9Var3 = this.E;
                        setPadding(M, b, M2, cu9Var3 != null ? ((tp9) cu9Var3).a(this.y) : bm.M(11.0f));
                    }
                    if (z3) {
                        yn9Var.setTextSize(1, i + 3);
                        yn9Var.setTypeface(bm.q1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockHeading2) {
                        yn9Var.setTextSize(1, i + 2);
                        yn9Var.setTypeface(bm.q1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockHeading3) {
                        yn9Var.setTextSize(1, i + 1);
                        yn9Var.setTypeface(bm.q1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockHeading4) {
                        yn9Var.setTextSize(1, i);
                        yn9Var.setTypeface(bm.q1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockHeading5) {
                        yn9Var.setTextSize(1, i - 1);
                        yn9Var.setTypeface(bm.q1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockHeading6) {
                        yn9Var.setTextSize(1, i - 2);
                        yn9Var.setTypeface(bm.q1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockFooter) {
                        yn9Var.setTextSize(1, i - 2);
                        yn9Var.setTypeface(null);
                        yn9Var.setTextColorKey(nwb.Pd);
                    } else {
                        yn9Var.setTextSize(1, (!(pageBlock2 instanceof TL_iv.pageBlockParagraph) || (vl0Var2 = this.y) == null || vl0Var2.k.isEmpty()) ? i : Math.max(8, i - 2));
                        yn9Var.setTypeface(null);
                    }
                    yn9Var.setAccentHint(false);
                    c = g7f.c(vl0Var);
                    int d = g7f.d(vl0Var);
                    if (c <= 0 || d > 0) {
                        z2 = vl0Var.b instanceof TL_iv.pageBlockPreformatted;
                        int paddingTop = getPaddingTop();
                        int paddingBottom = getPaddingBottom();
                        if (vl0Var.n) {
                            paddingTop = (vl0Var.l <= 0 ? 0 : bm.M(((r7 - 1) << 4) + 10)) + (z2 ? bm.M(f2) : 0);
                        }
                        if (vl0Var.o) {
                            paddingBottom = vl0Var.m <= 0 ? 0 : bm.M(((r8 - 1) << 4) + 10);
                        }
                        if (z2) {
                            c += bm.M(f);
                            d += bm.M(f);
                        }
                        if (kh6.a0) {
                            setPadding(getPaddingLeft() + c, paddingTop, getPaddingRight() + d, paddingBottom);
                        } else {
                            setPadding(getPaddingLeft() + d, paddingTop, getPaddingRight() + c, paddingBottom);
                        }
                    }
                    a(vl0Var);
                    J(vl0Var.b, false);
                    if (!String.valueOf(yn9Var.getText()).equals(y(vl0Var.b))) {
                        SpannableStringBuilder z5 = z(vl0Var.b);
                        if (jq9.F3(vl0Var.b)) {
                            SpannableString spannableString = new SpannableString(z5);
                            hu9.o(spannableString, 0, spannableString.length(), 1, false, null);
                            hu9.o(spannableString, 0, spannableString.length(), 2, false, null);
                            spannableStringBuilder = spannableString;
                        } else {
                            spannableStringBuilder = z5;
                        }
                        yn9Var.setTextSilently(dy3.n(spannableStringBuilder, yn9Var.getPaint().getFontMetricsInt(), false, null, 0, jq9.F3(vl0Var.b) ? 0.85f : 1.0f, 0));
                        D(yn9Var.getText());
                        yn9Var.f();
                        this.I = null;
                    }
                    D(yn9Var.getText());
                    K();
                    TL_iv.PageBlock pageBlock3 = vl0Var.b;
                    n = n(pageBlock3);
                    yn9 yn9Var2 = this.h;
                    if (n) {
                        yn9Var2.setVisibility(8);
                    } else {
                        g(pageBlock3);
                        yn9Var2.setTextSize(1, Math.max(8, bna.R0 - 2));
                        yn9Var2.setTypeface(bm.q1("fonts/rmedium.ttf"));
                        yn9Var2.setTextColorKey(nwb.Di);
                        yn9Var2.setAccentHint(true);
                        yn9Var2.setHint(kh6.M0(2131754005, null));
                        if (pageBlock3 instanceof TL_iv.pageBlockPullquote) {
                            yn9Var2.setGravity(49);
                        } else {
                            yn9Var2.setGravity(8388659);
                        }
                        if (!String.valueOf(yn9Var2.getText()).equals(hu9.l(h(pageBlock3)))) {
                            yn9Var2.setTextSilently(dy3.m(hu9.r(h(pageBlock3), null, true), yn9Var2.getPaint().getFontMetricsInt(), false, null, 0));
                            yn9Var2.f();
                        }
                        G();
                    }
                    B();
                }
                yn9Var.setInputType(147457);
                yn9Var.setAllowNewlines(false);
                yn9Var.setSoftEnterNewline(true);
                yn9Var.setGravity(49);
                yn9Var.setCenterEmptyHint(true);
                setPadding(bm.M(40.0f), bm.M(16.0f), bm.M(40.0f), bm.M(16.0f));
                yn9Var.setTextSize(1, Math.max(8, i - 2));
                yn9Var.setTypeface(bm.q1("fonts/ritalic.ttf"));
                yn9Var.setAccentHint(true);
            }
        }
        f2 = 24.0f;
        c = g7f.c(vl0Var);
        int d2 = g7f.d(vl0Var);
        if (c <= 0) {
        }
        z2 = vl0Var.b instanceof TL_iv.pageBlockPreformatted;
        int paddingTop2 = getPaddingTop();
        int paddingBottom2 = getPaddingBottom();
        if (vl0Var.n) {
        }
        if (vl0Var.o) {
        }
        if (z2) {
        }
        if (kh6.a0) {
        }
        a(vl0Var);
        J(vl0Var.b, false);
        if (!String.valueOf(yn9Var.getText()).equals(y(vl0Var.b))) {
        }
        D(yn9Var.getText());
        K();
        TL_iv.PageBlock pageBlock32 = vl0Var.b;
        n = n(pageBlock32);
        yn9 yn9Var22 = this.h;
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
        yn9 yn9Var;
        float f;
        pub textSelectionHelper;
        float f2;
        float f3;
        Canvas canvas3;
        float f4;
        int i;
        vl0 vl0Var = this.y;
        Paint paint = this.a0;
        LinearLayout linearLayout = this.b;
        iwb iwbVar = this.a;
        yn9 yn9Var2 = this.f;
        if (vl0Var != null) {
            TL_iv.PageBlock pageBlock = vl0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                paint.setColor(nwb.w0(nwb.ml, iwbVar));
                int c = g7f.c(this.y);
                int d = g7f.d(this.y);
                int width = getWidth();
                if (c > 0 || d > 0) {
                    int M = bm.M(16.0f) + c;
                    int M2 = bm.M(16.0f) + d;
                    i = kh6.a0 ? M2 : M;
                    int width2 = getWidth();
                    if (!kh6.a0) {
                        M = M2;
                    }
                    width = width2 - M;
                } else {
                    i = 0;
                }
                float M3 = (i > 0 || width < getWidth()) ? bm.M(8.0f) : 0;
                yn9Var = yn9Var2;
                canvas2 = canvas;
                canvas2.drawRoundRect(i, bm.M(7.0f), width, getHeight() - bm.M(7.0f), M3, M3, paint);
            } else {
                yn9Var = yn9Var2;
                if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                    if (this.K == null) {
                        dj9 dj9Var = new dj9(this);
                        this.K = dj9Var;
                        dj9Var.a(null, null, null, this.a, 1);
                        g7f.a(this.K, iwbVar);
                    }
                    RectF rectF = bm.P;
                    rectF.set(bm.M(16.0f), bm.M(8.0f), getWidth() - bm.M(16.0f), getHeight() - bm.M(8.0f));
                    float floor = (float) Math.floor(bna.T0 / 3.0f);
                    canvas3 = canvas;
                    this.K.c(floor, floor, floor, 1.0f, canvas3, rectF);
                    this.K.f(canvas3, rectF, 1.0f);
                } else {
                    canvas3 = canvas;
                    if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                        if (this.K == null) {
                            dj9 dj9Var2 = new dj9(this);
                            this.K = dj9Var2;
                            dj9Var2.a(null, null, null, this.a, 1);
                            g7f.a(this.K, iwbVar);
                        }
                        if (this.L == null) {
                            Drawable mutate = getContext().getResources().getDrawable(R.drawable.mini_quote).mutate();
                            this.L = mutate;
                            mutate.setColorFilter(new PorterDuffColorFilter(nwb.w0(nwb.Di, iwbVar), PorterDuff.Mode.SRC_IN));
                        }
                        Layout layout = yn9Var.getLayout();
                        float width3 = getWidth();
                        if (layout != null && !TextUtils.isEmpty(layout.getText())) {
                            f4 = 0.0f;
                            for (int i2 = 0; i2 < layout.getLineCount(); i2++) {
                                width3 = Math.min(width3, layout.getLineLeft(i2) + yn9Var.getPaddingLeft() + yn9Var.getLeft() + linearLayout.getLeft());
                                f4 = Math.max(f4, layout.getLineRight(i2) + yn9Var.getPaddingLeft() + yn9Var.getLeft() + linearLayout.getLeft());
                            }
                        } else if (yn9Var.getHint() != null) {
                            float measureText = yn9Var.getPaint().measureText(yn9Var.getHint().toString());
                            width3 = Math.min(width3, ((getWidth() - measureText) / 2.0f) + bm.M(2.0f));
                            f4 = Math.max(0.0f, ((getWidth() + measureText) / 2.0f) + bm.M(2.0f));
                        } else {
                            f4 = 0.0f;
                        }
                        yn9 yn9Var3 = this.h;
                        if (yn9Var3.getVisibility() == 0) {
                            Layout layout2 = yn9Var3.getLayout();
                            if (layout2 != null && !TextUtils.isEmpty(layout2.getText())) {
                                for (int i3 = 0; i3 < layout2.getLineCount(); i3++) {
                                    width3 = Math.min(width3, layout2.getLineLeft(i3) + yn9Var3.getPaddingLeft() + yn9Var3.getLeft());
                                    f4 = Math.max(f4, layout2.getLineRight(i3) + yn9Var3.getPaddingLeft() + yn9Var3.getLeft());
                                }
                            } else if (yn9Var3.getHint() != null) {
                                float measureText2 = yn9Var3.getPaint().measureText(yn9Var3.getHint().toString());
                                width3 = Math.min(width3, ((getWidth() - measureText2) / 2.0f) + bm.M(2.0f));
                                f4 = Math.max(f4, ((getWidth() + measureText2) / 2.0f) + bm.M(2.0f));
                            }
                        }
                        if (width3 < f4) {
                            float M4 = width3 - bm.M(30.0f);
                            float M5 = bm.M(30.0f) + f4;
                            float floor2 = (float) Math.floor(bna.T0 / 2.0f);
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
                                Layout layout3 = yn9Var.getLayout();
                                if (layout3 != null) {
                                    f2 = 0.0f;
                                    f3 = 0.0f;
                                    for (int i6 = 0; i6 < layout3.getLineCount(); i6++) {
                                        height2 = Math.min(height2, layout3.getLineTop(i6) + yn9Var.getPaddingTop() + getPaddingTop());
                                        width4 = Math.min(width4, layout3.getLineLeft(i6) + yn9Var.getPaddingLeft() + yn9Var.getLeft() + linearLayout.getLeft());
                                        f2 = Math.max(f2, layout3.getLineRight(i6) + yn9Var.getPaddingLeft() + yn9Var.getLeft() + linearLayout.getLeft());
                                        f3 = Math.max(height2, layout3.getLineBottom(i6) + yn9Var.getPaddingTop() + getPaddingTop());
                                    }
                                } else {
                                    f2 = 0.0f;
                                    f3 = 0.0f;
                                }
                                if (width4 < f2 && height2 < f3) {
                                    float M7 = width4 - bm.M(4.0f);
                                    paint.setColor(nwb.r1(0.05f, nwb.w0(nwb.G6, iwbVar)));
                                    canvas2.drawRoundRect(M7, height2 - bm.M(f), f2 + bm.M(4.0f), f3 + bm.M(f), bm.M(4.0f), bm.M(4.0f), paint);
                                }
                            }
                            cu9 cu9Var = this.E;
                            textSelectionHelper = cu9Var == null ? ((tp9) cu9Var).a.getTextSelectionHelper() : null;
                            if (textSelectionHelper != null) {
                                ArrayList arrayList = this.r;
                                arrayList.clear();
                                j(arrayList);
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    zub zubVar = (zub) arrayList.get(i7);
                                    canvas2.save();
                                    canvas2.translate(zubVar.getX(), zubVar.getY());
                                    textSelectionHelper.Y(canvas2, this, i7);
                                    canvas2.restore();
                                }
                            }
                            super.dispatchDraw(canvas);
                            if (m()) {
                                return;
                            }
                            if (this.M == null) {
                                this.M = new jf4(this);
                            }
                            TL_iv.pageBlockBlockquote pageblockblockquote = (TL_iv.pageBlockBlockquote) this.y.b;
                            int w0 = nwb.w0(nwb.Di, iwbVar);
                            int M8 = bm.M(3.333f);
                            this.M.c(canvas2, this.N, j07.x(16.0f, getWidth(), M8), j07.x(8.0f, getHeight(), M8), w0, pageblockblockquote.collapsed, i());
                            return;
                        }
                    }
                }
                canvas2 = canvas3;
            }
        } else {
            canvas2 = canvas;
            yn9Var = yn9Var2;
        }
        f = 2.0f;
        if (this.W) {
        }
        cu9 cu9Var2 = this.E;
        if (cu9Var2 == null) {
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
                        cu9 cu9Var = this.E;
                        if (cu9Var != null) {
                            jq9 jq9Var = ((tp9) cu9Var).a;
                            wo9 wo9Var = jq9Var.S3;
                            if (wo9Var != null) {
                                wo9Var.g();
                            }
                            jq9Var.q3.onContentChanged();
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
            yn9 yn9Var = this.h;
            if (yn9Var.getVisibility() == 0 && (layout = yn9Var.getLayout()) != null && layout.getLineCount() > 0) {
                if (this.M == null) {
                    this.M = new jf4(this);
                }
                int lineCount = layout.getLineCount() - 1;
                int measuredHeight = this.b.getMeasuredHeight() + getPaddingTop();
                float lineRight = layout.getLineRight(lineCount) + yn9Var.getPaddingLeft() + getPaddingLeft();
                float lineTop = layout.getLineTop(lineCount) + yn9Var.getPaddingTop() + measuredHeight;
                float lineBottom = layout.getLineBottom(lineCount) + yn9Var.getPaddingTop() + measuredHeight;
                int M = bm.M(3.333f);
                float x = j07.x(16.0f, i, M);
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
        vl0 vl0Var = this.y;
        if (vl0Var != null) {
            g(vl0Var.b);
        }
        yn9 yn9Var = this.h;
        if (yn9Var.getVisibility() != 0) {
            yn9Var.setVisibility(0);
            requestLayout();
        }
        yn9Var.P();
        yn9Var.setSelection(yn9Var.length());
    }

    public yn9 getAuthorEditText() {
        return this.h;
    }

    public yn9 getEditText() {
        return this.f;
    }

    public vl0 getRow() {
        return this.y;
    }

    public up4 getStyleDelegate() {
        return this.f;
    }

    public final boolean i() {
        Layout layout;
        return m() && (layout = this.f.getLayout()) != null && layout.getLineCount() > 3;
    }

    @Override // oub
    public final void j(ArrayList arrayList) {
        Layout layout;
        yn9 yn9Var = this.f;
        Layout layout2 = yn9Var.getLayout();
        if (layout2 != null) {
            LinearLayout linearLayout = this.b;
            arrayList.add(new gt9(layout2, yn9Var.getPaddingLeft() + yn9Var.getLeft() + linearLayout.getLeft(), yn9Var.getPaddingTop() + yn9Var.getTop() + linearLayout.getTop(), (byte) 1));
        }
        yn9 yn9Var2 = this.h;
        if (yn9Var2.getVisibility() != 0 || (layout = yn9Var2.getLayout()) == null) {
            return;
        }
        arrayList.add(new gt9(layout, yn9Var2.getPaddingLeft() + yn9Var2.getLeft(), yn9Var2.getPaddingTop() + yn9Var2.getTop(), (byte) 2));
    }

    public final boolean l() {
        return this.h.getVisibility() == 0;
    }

    public final boolean m() {
        vl0 vl0Var = this.y;
        return vl0Var != null && (vl0Var.b instanceof TL_iv.pageBlockBlockquote);
    }

    public final void o(boolean z) {
        cu9 cu9Var;
        this.f.setHint(getHint());
        if (z || (cu9Var = this.E) == null) {
            return;
        }
        ((tp9) cu9Var).a.q3.b(this, null);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        H();
        yn9 yn9Var = this.h;
        if (yn9Var.getVisibility() == 8) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        LinearLayout linearLayout = this.b;
        linearLayout.layout(paddingLeft, paddingTop, linearLayout.getMeasuredWidth() + paddingLeft, linearLayout.getMeasuredHeight() + paddingTop);
        int measuredHeight = linearLayout.getMeasuredHeight() + paddingTop;
        yn9Var.layout(paddingLeft, measuredHeight, yn9Var.getMeasuredWidth() + paddingLeft, yn9Var.getMeasuredHeight() + measuredHeight);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        F();
        int size = View.MeasureSpec.getSize(i);
        yn9 yn9Var = this.h;
        if (yn9Var.getVisibility() == 8) {
            this.P = 0;
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
            return;
        }
        int max = Math.max(0, (size - getPaddingLeft()) - getPaddingRight());
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30);
        LinearLayout linearLayout = this.b;
        linearLayout.measure(makeMeasureSpec, 0);
        yn9Var.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30), 0);
        int paddingBottom = getPaddingBottom() + yn9Var.getMeasuredHeight() + linearLayout.getMeasuredHeight() + getPaddingTop();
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

    @Override // fwb
    public final void updateColors() {
        try {
            I();
            if (getBackground() instanceof po9) {
                ((po9) getBackground()).a(nwb.w0(nwb.d6, this.a));
                invalidate();
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    public final void v() {
        vl0 vl0Var = this.y;
        if (vl0Var == null || !n(vl0Var.b)) {
            return;
        }
        TL_iv.PageBlock pageBlock = this.y.b;
        TL_iv.RichText f = hu9.f(this.h.getText());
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
        jf4 jf4Var = this.M;
        if (jf4Var != null) {
            return drawable == ((ho) jf4Var.e) || drawable == ((v99) jf4Var.f);
        }
        return false;
    }

    public final void w() {
        vl0 vl0Var = this.y;
        if (vl0Var != null) {
            b(vl0Var.b, this.f.getText());
        }
    }
}
