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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class so9 extends FrameLayout implements hqb, pob {
    public po9 E;
    public boolean F;
    public boolean G;
    public nj9 H;
    public String I;
    public int J;
    public id9 K;
    public Drawable L;
    public vc4 M;
    public final RectF N;
    public boolean O;
    public int P;
    public yk Q;
    public int R;
    public int S;
    public boolean T;
    public Drawable U;
    public int V;
    public boolean W;
    public final kqb a;
    public final Paint a0;
    public final LinearLayout b;
    public final View c;
    public final t8 d;
    public final vs8 e;
    public final mi9 f;
    public final mi9 h;
    public boolean n;
    public final ArrayList r;
    public LinearLayout s;
    public TextView w;
    public ImageView x;
    public mk0 y;

    public so9(Context context, kqb kqbVar) {
        super(context);
        this.r = new ArrayList();
        this.N = new RectF();
        this.R = -1;
        this.S = -1;
        final byte b = 1;
        this.a0 = new Paint(1);
        this.a = kqbVar;
        setPadding(gl.M(16.0f), gl.M(5.0f), gl.M(16.0f), gl.M(4.66f));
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
        t8Var.setPaddingRelative(gl.M(6.0f), 0, 0, 0);
        t8Var.setSingleLine(true);
        t8Var.setIncludeFontPadding(false);
        t8Var.setTextSize(1, 16.0f);
        linearLayout.addView(t8Var, que.o(18, -2));
        vs8 vs8Var = new vs8(context, kqbVar);
        this.e = vs8Var;
        vs8Var.setVisibility(8);
        vs8Var.setOnClickListener(new ko9(this, b2));
        linearLayout.addView(vs8Var, que.o(18, -2));
        mi9 mi9Var = new mi9(context, kqbVar);
        this.f = mi9Var;
        mi9Var.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
        mi9Var.setListener(new no9(this));
        mi9Var.setDelegate(new fu3(this) { // from class: lo9
            public final /* synthetic */ so9 b;

            {
                this.b = this;
            }

            @Override // fu3
            public final void c() {
                byte b3 = b2;
                so9 so9Var = this.b;
                switch (b3) {
                    case 0:
                        if (!so9Var.T && so9Var.y != null) {
                            so9Var.K();
                            so9.b(so9Var.y.b, so9Var.f.getText());
                            po9 po9Var = so9Var.E;
                            if (po9Var != null) {
                                ((hk9) po9Var).a.Z3();
                                break;
                            }
                        }
                        break;
                    default:
                        if (so9Var.y != null) {
                            so9Var.v();
                            po9 po9Var2 = so9Var.E;
                            if (po9Var2 != null) {
                                ((hk9) po9Var2).a.Z3();
                                break;
                            }
                        }
                        break;
                }
            }
        });
        mi9Var.setOnFocusChangeListener(new ts0(this, (byte) 17));
        linearLayout.addView(mi9Var, que.l(1.0f, 0, -2));
        addView(linearLayout, que.e(-1, -2, 51));
        mi9 mi9Var2 = new mi9(context, kqbVar);
        this.h = mi9Var2;
        mi9Var2.setPadding(gl.M(2.0f), gl.M(2.0f), gl.M(2.0f), gl.M(1.0f));
        mi9Var2.setAllowNewlines(false);
        mi9Var2.setInputType(147457);
        mi9Var2.setListener(new oo9(this));
        mi9Var2.setDelegate(new fu3(this) { // from class: lo9
            public final /* synthetic */ so9 b;

            {
                this.b = this;
            }

            @Override // fu3
            public final void c() {
                byte b3 = b;
                so9 so9Var = this.b;
                switch (b3) {
                    case 0:
                        if (!so9Var.T && so9Var.y != null) {
                            so9Var.K();
                            so9.b(so9Var.y.b, so9Var.f.getText());
                            po9 po9Var = so9Var.E;
                            if (po9Var != null) {
                                ((hk9) po9Var).a.Z3();
                                break;
                            }
                        }
                        break;
                    default:
                        if (so9Var.y != null) {
                            so9Var.v();
                            po9 po9Var2 = so9Var.E;
                            if (po9Var2 != null) {
                                ((hk9) po9Var2).a.Z3();
                                break;
                            }
                        }
                        break;
                }
            }
        });
        mi9Var2.setVisibility(8);
        addView(mi9Var2, que.e(-1, -2, 51));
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
        pageBlock.text = uo9.f(charSequence);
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
        mk0 mk0Var = this.y;
        if (mk0Var != null) {
            TL_iv.PageBlock pageBlock = mk0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockHeading1) {
                return sc6.M0(mk0Var.p ? 2131753999 : 2131754015, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockHeading2) {
                return sc6.M0(2131754014, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockHeading3) {
                return sc6.M0(2131754013, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockHeading4) {
                return sc6.M0(2131754012, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockHeading5) {
                return sc6.M0(2131754011, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockHeading6) {
                return sc6.M0(2131754010, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                return sc6.M0(2131754004, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                return sc6.M0(2131754001, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                return sc6.M0(2131754001, null);
            }
            if (mk0Var.q) {
                return sc6.M0(2131754000, null);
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

    public static boolean j(mi9 mi9Var, int i, int i2, int i3, int i4) {
        return mi9Var.length() == 0 && i3 >= i && i3 <= mi9Var.getWidth() + i && i4 >= i2 && i4 <= mi9Var.getHeight() + i2;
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

    public static ro9 q(mk0 mk0Var, String str) {
        int i;
        int i2;
        char charAt;
        char charAt2;
        if (str == null || mk0Var == null) {
            return null;
        }
        String trim = str.trim();
        int i3 = 2;
        if (trim.length() == 3 && (((charAt2 = trim.charAt(0)) == '-' || charAt2 == '*' || charAt2 == '_') && trim.charAt(1) == charAt2 && trim.charAt(2) == charAt2)) {
            return new ro9(new TL_iv.pageBlockDivider(), 0, 0);
        }
        String lowerCase = trim.toLowerCase();
        if (lowerCase.length() == 3 && lowerCase.charAt(0) == '/' && lowerCase.charAt(1) == 'h' && (charAt = lowerCase.charAt(2)) >= '1' && charAt <= '6') {
            return new ro9(u(charAt - '0'), mk0Var.c, mk0Var.d);
        }
        if (lowerCase.equals("/code") || lowerCase.equals("/pre") || lowerCase.equals("/preformatted")) {
            return new ro9(new TL_iv.pageBlockPreformatted(), 0, 0);
        }
        if (lowerCase.equals("/footer")) {
            return new ro9(new TL_iv.pageBlockFooter(), 0, 0);
        }
        if (lowerCase.equals("/quote") || lowerCase.equals("/blockquote")) {
            TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
            pageblockblockquote.caption = new TL_iv.textEmpty();
            return new ro9(pageblockblockquote, 0, 0);
        }
        if (lowerCase.equals("/pullquote")) {
            TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
            pageblockpullquote.caption = new TL_iv.textEmpty();
            return new ro9(pageblockpullquote, 0, 0);
        }
        if (!lowerCase.equals("/table") && !lowerCase.startsWith("/table ")) {
            return null;
        }
        if (lowerCase.length() > 7) {
            String trim2 = lowerCase.substring(7).trim();
            int indexOf = trim2.indexOf(ep7.E1);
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
                return new ro9(t(i3, i), 0, 0);
            }
        }
        i = 2;
        return new ro9(t(i3, i), 0, 0);
    }

    public static ro9 r(mk0 mk0Var, String str) {
        int length;
        char charAt;
        if (mk0Var == null || str == null || (length = str.length()) < 2) {
            return null;
        }
        int i = length - 1;
        if (str.charAt(i) != ' ') {
            return null;
        }
        TL_iv.PageBlock pageBlock = mk0Var.b;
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
            return new ro9(u(i2), mk0Var.c, mk0Var.d);
        }
        if (!z) {
            return null;
        }
        if (mk0Var.c == 0 && length == 2) {
            char charAt2 = str.charAt(0);
            if (charAt2 == '-' || charAt2 == '*' || charAt2 == '+') {
                TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                c(pageblockparagraph, "");
                return new ro9(pageblockparagraph, 1, 0);
            }
            if (charAt2 == '|') {
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                return new ro9(pageblockblockquote, 0, 0);
            }
        }
        if (mk0Var.c == 0 && length == 3 && str.charAt(0) == '[' && str.charAt(1) == ']') {
            return s(false);
        }
        if (mk0Var.c == 0 && length == 4 && str.charAt(0) == '[' && str.charAt(2) == ']') {
            char charAt3 = str.charAt(1);
            if (charAt3 == ' ') {
                return s(false);
            }
            if (charAt3 == 'x' || charAt3 == 'X') {
                return s(true);
            }
        }
        if (mk0Var.c == 0 && length == 3 && Character.isDigit(str.charAt(0)) && ((charAt = str.charAt(1)) == '.' || charAt == ')')) {
            TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
            c(pageblockparagraph2, "");
            return new ro9(pageblockparagraph2, 1, 1);
        }
        if (mk0Var.c != 0 || length != 4) {
            return null;
        }
        char charAt4 = str.charAt(0);
        if ((charAt4 == '-' || charAt4 == '*' || charAt4 == '_') && str.charAt(1) == charAt4 && str.charAt(2) == charAt4) {
            return new ro9(new TL_iv.pageBlockDivider(), 0, 0);
        }
        if (charAt4 == '`' && str.charAt(1) == '`' && str.charAt(2) == '`') {
            return new ro9(new TL_iv.pageBlockPreformatted(), 0, 0);
        }
        return null;
    }

    public static ro9 s(boolean z) {
        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
        c(pageblockparagraph, "");
        return new ro9(pageblockparagraph, 1, 0, true, z);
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
                pagetablerow.cells.add(plb.f());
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

    public static boolean x(mi9 mi9Var, int i, int i2, int i3, int i4) {
        int lineForVertical;
        Layout layout = mi9Var.getLayout();
        if (layout != null && mi9Var.length() != 0) {
            int paddingLeft = i3 - (mi9Var.getPaddingLeft() + i);
            int paddingTop = i4 - (mi9Var.getPaddingTop() + i2);
            if (paddingTop >= 0 && paddingTop < layout.getHeight() && (lineForVertical = layout.getLineForVertical(paddingTop)) >= 0 && lineForVertical < layout.getLineCount()) {
                int M = gl.M(24.0f);
                int max = Math.max(0, (mi9Var.getWidth() - mi9Var.getPaddingLeft()) - mi9Var.getPaddingRight());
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
        return uo9.l(pageBlock.text);
    }

    public static SpannableStringBuilder z(TL_iv.PageBlock pageBlock) {
        if (pageBlock == null) {
            return null;
        }
        return uo9.r(pageBlock.text, pageBlock, true);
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
        mk0 mk0Var = this.y;
        byte b = 1;
        if (mk0Var != null) {
            TL_iv.PageBlock pageBlock = mk0Var.b;
            if ((pageBlock instanceof TL_iv.pageBlockPreformatted) && !TextUtils.isEmpty(((TL_iv.pageBlockPreformatted) pageBlock).language)) {
                nj9 nj9Var = new nj9(this, b);
                this.H = nj9Var;
                postDelayed(nj9Var, 100L);
                return;
            }
        }
        this.J++;
        Editable text = this.f.getText();
        if (text != null) {
            for (ok2 ok2Var : (ok2[]) text.getSpans(0, text.length(), ok2.class)) {
                text.removeSpan(ok2Var);
            }
        }
        this.I = null;
    }

    public final void C(uh9 uh9Var) {
        if (this.E == null || this.y == null || uh9Var == null) {
            return;
        }
        List<String> list = uh9Var.c;
        if (list.isEmpty()) {
            return;
        }
        for (String str : list) {
            int p = p(str);
            if (p != 0) {
                ((hk9) this.E).c(this.y, p);
                return;
            }
            ro9 q = q(this.y, str);
            if (q == null) {
                q = r(this.y, me4.o(str, " "));
            }
            if (q != null) {
                ((hk9) this.E).d(this.y, q.a, q.b, q.c, q.d, q.e);
                return;
            }
        }
    }

    public final void D(Editable editable) {
        mk0 mk0Var = this.y;
        if (mk0Var != null && xk9.B3(mk0Var.b) && km8.A(editable)) {
            mi9 mi9Var = this.f;
            Paint.FontMetricsInt fontMetricsInt = mi9Var.getPaint().getFontMetricsInt();
            int max = Math.max(1, Math.round((mi9Var.getTextSize() * 0.85f) / 1.2f));
            for (vv3 vv3Var : (vv3[]) editable.getSpans(0, editable.length(), vv3.class)) {
                vv3Var.b = 0.85f;
            }
            for (gm gmVar : (gm[]) editable.getSpans(0, editable.length(), gm.class)) {
                gmVar.replaceFontMetrics(fontMetricsInt);
                gmVar.setSize(max);
            }
        }
    }

    public final void F() {
        po9 po9Var;
        mk0 mk0Var = this.y;
        if (mk0Var == null || mk0Var.c <= 0 || (po9Var = this.E) == null) {
            return;
        }
        int b = ((hk9) po9Var).b(mk0Var);
        int a = ((hk9) this.E).a(this.y);
        mk0 mk0Var2 = this.y;
        if (mk0Var2.n) {
            b = mk0Var2.l <= 0 ? 0 : gl.M(((r0 - 1) << 4) + 10);
        }
        mk0 mk0Var3 = this.y;
        if (mk0Var3.o) {
            a = mk0Var3.m <= 0 ? 0 : gl.M(((r1 - 1) << 4) + 10);
        }
        if (b == getPaddingTop() && a == getPaddingBottom()) {
            return;
        }
        setPadding(getPaddingLeft(), b, getPaddingRight(), a);
    }

    public final void G() {
        mk0 mk0Var = this.y;
        mi9 mi9Var = this.f;
        mi9 mi9Var2 = this.h;
        if (mk0Var != null && n(mk0Var.b) && (mi9Var.length() > 0 || mi9Var2.length() > 0)) {
            if (mi9Var2.getVisibility() != 0) {
                mi9Var2.setVisibility(0);
                requestLayout();
                return;
            }
            return;
        }
        if (mi9Var2.getVisibility() != 8) {
            if (mi9Var2.isFocused()) {
                mi9Var.requestFocus();
            }
            mi9Var2.setVisibility(8);
            requestLayout();
        }
    }

    public final void H() {
        int i;
        Layout layout;
        int lineStart;
        mi9 mi9Var = this.f;
        if (mi9Var.getText() != null) {
            Editable text = mi9Var.getText();
            int i2 = -1;
            if (!m() || !((TL_iv.pageBlockBlockquote) this.y.b).collapsed || (layout = mi9Var.getLayout()) == null || layout.getLineCount() <= 3 || (lineStart = layout.getLineStart(3)) >= (i = text.length())) {
                i = -1;
            } else {
                i2 = lineStart;
            }
            if (i2 == this.R && i == this.S) {
                return;
            }
            this.T = true;
            try {
                yk ykVar = this.Q;
                if (ykVar != null) {
                    text.removeSpan(ykVar);
                }
                if (i2 >= 0) {
                    yk ykVar2 = this.Q;
                    if (ykVar2 == null) {
                        ykVar2 = new yk(this, (byte) 2);
                        this.Q = ykVar2;
                    }
                    text.setSpan(ykVar2, i2, i, 33);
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
        mi9 mi9Var = this.h;
        if (mi9Var != null) {
            mi9Var.updateColors();
        }
        int i = pqb.G6;
        kqb kqbVar = this.a;
        this.d.setTextColor(pqb.v0(i, kqbVar));
        if (this.L != null) {
            int v0 = pqb.v0(pqb.Fi, kqbVar);
            Drawable drawable = this.L;
            if (drawable != this.U || v0 != this.V) {
                this.U = drawable;
                this.V = v0;
                drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            }
        }
        id9 id9Var = this.K;
        if (id9Var != null) {
            l0f.a(id9Var, kqbVar);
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
            gl.C2(linearLayout);
            this.s = null;
        }
        if (this.s == null) {
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            this.s = linearLayout2;
            linearLayout2.setOrientation(0);
            LinearLayout linearLayout3 = this.s;
            int i = pqb.i6;
            nrb.R(linearLayout3, pqb.Y(pqb.v0(i, this.a), gl.M(3.0f), gl.M(3.0f)), null, nrb.M(i), this.a);
            this.s.setPadding(gl.M(6.0f), gl.M(2.0f), gl.M(2.0f), gl.M(2.0f));
            addView(this.s, que.d(-2, -2.0f, 53, 0.0f, -15.0f, -5.0f, 0.0f));
            TextView textView = new TextView(getContext());
            this.w = textView;
            byte b = 1;
            textView.setTextSize(1, 12.0f);
            this.w.setGravity(17);
            this.s.addView(this.w, que.t(-2, -2, 16, 0, 0, 0, 0));
            ImageView imageView = new ImageView(getContext());
            this.x = imageView;
            imageView.setImageResource(R.drawable.arrows_select);
            this.s.addView(this.x, que.s(16, 16, 16, 0.0f, 0.66f, 0.0f, 0.0f));
            bp8 bp8Var = vk2.a;
            synchronized (bp8Var.a) {
                if (!bp8Var.f) {
                    bp8Var.b.execute(new wo8(bp8Var, (byte) 1));
                }
            }
            this.s.setOnClickListener(new ko9(this, b));
            this.s.setOnLongClickListener(new mo9());
        }
        String str = ((TL_iv.pageBlockPreformatted) pageBlock).language;
        int i2 = pqb.G6;
        pqb.p1(TextUtils.isEmpty(str) ? 0.5f : 0.75f, pqb.v0(i2, this.a));
        jrb K = nrb.K(TextUtils.isEmpty(str) ? 0.5f : 0.75f, i2);
        ImageView imageView2 = this.x;
        kqb kqbVar = this.a;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        int i3 = K.a;
        float f = K.d;
        int P = nrb.P(i3, -1, 2, f, kqbVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView2.setColorFilter(porterDuffColorFilter);
        nrb.N(imageView2, 5, i3, -1, 2, f, kqbVar, P, porterDuffColorFilter).h = mode;
        nrb.Y(this.w, K, this.a);
        boolean isEmpty = TextUtils.isEmpty(str);
        TextView textView2 = this.w;
        if (isEmpty) {
            textView2.setText(sc6.M0(2131754002, null));
        } else {
            textView2.setText(v57.b(str));
        }
        this.s.setVisibility(0);
    }

    public final void K() {
        mk0 mk0Var = this.y;
        boolean z = false;
        if (mk0Var != null && mk0Var.d > 0) {
            mi9 mi9Var = this.f;
            if (mi9Var.length() > 0 && (mi9Var.c(0, 1) & 1) != 0) {
                z = true;
            }
        }
        this.d.setTypeface(z ? gl.o() : null);
        mk0 mk0Var2 = this.y;
        if (mk0Var2 == null || mk0Var2.d <= 0) {
            return;
        }
        a(mk0Var2);
    }

    public final void a(mk0 mk0Var) {
        int e;
        int i;
        mk0 mk0Var2;
        int i2;
        int i3 = mk0Var.c;
        vs8 vs8Var = this.e;
        t8 t8Var = this.d;
        View view = this.c;
        if (i3 <= 0) {
            view.setVisibility(8);
            t8Var.setVisibility(8);
            vs8Var.setVisibility(8);
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        layoutParams.width = gl.M(24.0f) * (i3 - 1);
        view.setLayoutParams(layoutParams);
        view.setVisibility(i3 > 1 ? 0 : 8);
        if (mk0Var.e) {
            t8Var.setVisibility(8);
            vs8Var.setVisibility(0);
            ((CheckBoxBase) vs8Var.b).f(-1, mk0Var.f, false);
            return;
        }
        vs8Var.setVisibility(8);
        t8Var.setVisibility(0);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) t8Var.getLayoutParams();
        if (mk0Var.d == 0) {
            e = gl.M(18.0f);
        } else {
            po9 po9Var = this.E;
            if (po9Var != null) {
                TextPaint paint = t8Var.getPaint();
                ArrayList arrayList = ((hk9) po9Var).a.t3;
                int indexOf = arrayList.indexOf(mk0Var);
                if (indexOf < 0 || (i = mk0Var.c) <= 0 || mk0Var.d <= 0) {
                    e = uv6.e(10.0f, (int) Math.ceil(paint.measureText(ck9.l(new StringBuilder(), mk0Var.d, "."))), gl.M(28.0f));
                } else {
                    int i4 = indexOf;
                    while (i4 > 0) {
                        mk0 mk0Var3 = (mk0) arrayList.get(i4 - 1);
                        int i5 = mk0Var3.c;
                        if (i5 < i || (i5 == i && mk0Var3.d <= 0)) {
                            break;
                        } else {
                            i4--;
                        }
                    }
                    int i6 = indexOf + 1;
                    while (i6 < arrayList.size() && (i2 = (mk0Var2 = (mk0) arrayList.get(i6)).c) >= i && (i2 != i || mk0Var2.d > 0)) {
                        i6++;
                    }
                    Paint paint2 = new Paint(paint);
                    paint2.setTypeface(gl.o());
                    float f = 0.0f;
                    while (i4 < i6) {
                        mk0 mk0Var4 = (mk0) arrayList.get(i4);
                        if (mk0Var4.c == i && mk0Var4.d > 0) {
                            f = Math.max(f, paint2.measureText(mk0Var4.d + "."));
                        }
                        i4++;
                    }
                    e = uv6.e(10.0f, (int) Math.ceil(f), gl.M(28.0f));
                }
            } else {
                int M = gl.M(28.0f);
                TextPaint paint3 = t8Var.getPaint();
                e = uv6.e(10.0f, (int) Math.ceil(paint3.measureText(mk0Var.d + ".")), M);
            }
        }
        if (layoutParams2.width != e) {
            layoutParams2.width = e;
            t8Var.setLayoutParams(layoutParams2);
        }
        t8Var.setText(mk0Var.d == 0 ? "" : ck9.l(new StringBuilder(), mk0Var.d, "."));
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.Fi));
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
    public final void d(mk0 mk0Var, po9 po9Var, boolean z) {
        float f;
        float f2;
        mk0 mk0Var2;
        int c;
        boolean z2;
        boolean n;
        SpannableStringBuilder spannableStringBuilder;
        this.y = mk0Var;
        this.E = po9Var;
        this.F = z;
        this.S = -1;
        this.R = -1;
        TL_iv.PageBlock pageBlock = mk0Var.b;
        mi9 mi9Var = this.f;
        mi9Var.setBlock(pageBlock);
        TL_iv.PageBlock pageBlock2 = mk0Var.b;
        int i = kha.S0;
        mi9Var.setCenterEmptyHint(false);
        mi9Var.setHint(getHint());
        mi9Var.setTextColorKey(pqb.G6);
        mi9Var.setLineSpacing(0.0f, 1.0f);
        if (pageBlock2 instanceof TL_iv.pageBlockPreformatted) {
            f = 8.0f;
            setPadding(gl.M(16.0f), gl.M(31.0f), gl.M(16.0f), gl.M(19.0f));
            mi9Var.setInputType(655505);
            mi9Var.setAllowNewlines(true);
            mi9Var.setSoftEnterNewline(false);
            mi9Var.setGravity(8388659);
            mi9Var.setTextSize(1, i - 1);
            mi9Var.setTypeface(Typeface.MONOSPACE);
            mi9Var.setLineSpacing(mi9Var.getPaint().getFontSpacing() * 0.3f, 1.0f);
            mi9Var.setAccentHint(false);
        } else {
            f = 8.0f;
            if (pageBlock2 instanceof TL_iv.pageBlockBlockquote) {
                mi9Var.setInputType(147457);
                mi9Var.setAllowNewlines(false);
                mi9Var.setSoftEnterNewline(false);
                mi9Var.setGravity(8388659);
                setPadding(gl.M(28.0f), gl.M(16.0f), gl.M(24.0f), gl.M(16.0f));
                mi9Var.setTextSize(1, Math.max(8, i - 2));
                mi9Var.setTypeface(null);
                mi9Var.setAccentHint(true);
            } else {
                if (!(pageBlock2 instanceof TL_iv.pageBlockPullquote)) {
                    mi9Var.setInputType(147457);
                    mi9Var.setAllowNewlines(false);
                    mi9Var.setSoftEnterNewline(false);
                    mi9Var.setGravity(8388659);
                    boolean z3 = pageBlock2 instanceof TL_iv.pageBlockHeading1;
                    boolean z4 = z3 || (pageBlock2 instanceof TL_iv.pageBlockHeading2) || (pageBlock2 instanceof TL_iv.pageBlockHeading3) || (pageBlock2 instanceof TL_iv.pageBlockHeading4) || (pageBlock2 instanceof TL_iv.pageBlockHeading5) || (pageBlock2 instanceof TL_iv.pageBlockHeading6);
                    f2 = 24.0f;
                    setPadding(gl.M(16.0f), gl.M(z4 ? 11.0f : 5.0f), gl.M(16.0f), gl.M(z4 ? 7.0f : 4.66f));
                    mk0 mk0Var3 = this.y;
                    if (mk0Var3 != null && mk0Var3.c > 0) {
                        int M = gl.M(16.0f);
                        po9 po9Var2 = this.E;
                        int b = po9Var2 != null ? ((hk9) po9Var2).b(this.y) : gl.M(8.0f);
                        int M2 = gl.M(16.0f);
                        po9 po9Var3 = this.E;
                        setPadding(M, b, M2, po9Var3 != null ? ((hk9) po9Var3).a(this.y) : gl.M(11.0f));
                    }
                    if (z3) {
                        mi9Var.setTextSize(1, i + 3);
                        mi9Var.setTypeface(gl.o1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockHeading2) {
                        mi9Var.setTextSize(1, i + 2);
                        mi9Var.setTypeface(gl.o1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockHeading3) {
                        mi9Var.setTextSize(1, i + 1);
                        mi9Var.setTypeface(gl.o1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockHeading4) {
                        mi9Var.setTextSize(1, i);
                        mi9Var.setTypeface(gl.o1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockHeading5) {
                        mi9Var.setTextSize(1, i - 1);
                        mi9Var.setTypeface(gl.o1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockHeading6) {
                        mi9Var.setTextSize(1, i - 2);
                        mi9Var.setTypeface(gl.o1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockFooter) {
                        mi9Var.setTextSize(1, i - 2);
                        mi9Var.setTypeface(null);
                        mi9Var.setTextColorKey(pqb.Pd);
                    } else {
                        mi9Var.setTextSize(1, (!(pageBlock2 instanceof TL_iv.pageBlockParagraph) || (mk0Var2 = this.y) == null || mk0Var2.k.isEmpty()) ? i : Math.max(8, i - 2));
                        mi9Var.setTypeface(null);
                    }
                    mi9Var.setAccentHint(false);
                    c = l0f.c(mk0Var);
                    int d = l0f.d(mk0Var);
                    if (c <= 0 || d > 0) {
                        z2 = mk0Var.b instanceof TL_iv.pageBlockPreformatted;
                        int paddingTop = getPaddingTop();
                        int paddingBottom = getPaddingBottom();
                        if (mk0Var.n) {
                            paddingTop = (mk0Var.l <= 0 ? 0 : gl.M(((r7 - 1) << 4) + 10)) + (z2 ? gl.M(f2) : 0);
                        }
                        if (mk0Var.o) {
                            paddingBottom = mk0Var.m <= 0 ? 0 : gl.M(((r8 - 1) << 4) + 10);
                        }
                        if (z2) {
                            c += gl.M(f);
                            d += gl.M(f);
                        }
                        if (sc6.a0) {
                            setPadding(getPaddingLeft() + c, paddingTop, getPaddingRight() + d, paddingBottom);
                        } else {
                            setPadding(getPaddingLeft() + d, paddingTop, getPaddingRight() + c, paddingBottom);
                        }
                    }
                    a(mk0Var);
                    J(mk0Var.b, false);
                    if (!String.valueOf(mi9Var.getText()).equals(y(mk0Var.b))) {
                        SpannableStringBuilder z5 = z(mk0Var.b);
                        if (xk9.B3(mk0Var.b)) {
                            SpannableString spannableString = new SpannableString(z5);
                            uo9.o(spannableString, 0, spannableString.length(), 1, false, null);
                            uo9.o(spannableString, 0, spannableString.length(), 2, false, null);
                            spannableStringBuilder = spannableString;
                        } else {
                            spannableStringBuilder = z5;
                        }
                        mi9Var.setTextSilently(yv3.n(spannableStringBuilder, mi9Var.getPaint().getFontMetricsInt(), false, null, 0, xk9.B3(mk0Var.b) ? 0.85f : 1.0f, 0));
                        D(mi9Var.getText());
                        mi9Var.f();
                        this.I = null;
                    }
                    D(mi9Var.getText());
                    K();
                    TL_iv.PageBlock pageBlock3 = mk0Var.b;
                    n = n(pageBlock3);
                    mi9 mi9Var2 = this.h;
                    if (n) {
                        mi9Var2.setVisibility(8);
                    } else {
                        g(pageBlock3);
                        mi9Var2.setTextSize(1, Math.max(8, kha.S0 - 2));
                        mi9Var2.setTypeface(gl.o1("fonts/rmedium.ttf"));
                        mi9Var2.setTextColorKey(pqb.Fi);
                        mi9Var2.setAccentHint(true);
                        mi9Var2.setHint(sc6.M0(2131754005, null));
                        if (pageBlock3 instanceof TL_iv.pageBlockPullquote) {
                            mi9Var2.setGravity(49);
                        } else {
                            mi9Var2.setGravity(8388659);
                        }
                        if (!String.valueOf(mi9Var2.getText()).equals(uo9.l(h(pageBlock3)))) {
                            mi9Var2.setTextSilently(yv3.m(uo9.r(h(pageBlock3), null, true), mi9Var2.getPaint().getFontMetricsInt(), false, null, 0));
                            mi9Var2.f();
                        }
                        G();
                    }
                    B();
                }
                mi9Var.setInputType(147457);
                mi9Var.setAllowNewlines(false);
                mi9Var.setSoftEnterNewline(true);
                mi9Var.setGravity(49);
                mi9Var.setCenterEmptyHint(true);
                setPadding(gl.M(40.0f), gl.M(16.0f), gl.M(40.0f), gl.M(16.0f));
                mi9Var.setTextSize(1, Math.max(8, i - 2));
                mi9Var.setTypeface(gl.o1("fonts/ritalic.ttf"));
                mi9Var.setAccentHint(true);
            }
        }
        f2 = 24.0f;
        c = l0f.c(mk0Var);
        int d2 = l0f.d(mk0Var);
        if (c <= 0) {
        }
        z2 = mk0Var.b instanceof TL_iv.pageBlockPreformatted;
        int paddingTop2 = getPaddingTop();
        int paddingBottom2 = getPaddingBottom();
        if (mk0Var.n) {
        }
        if (mk0Var.o) {
        }
        if (z2) {
        }
        if (sc6.a0) {
        }
        a(mk0Var);
        J(mk0Var.b, false);
        if (!String.valueOf(mi9Var.getText()).equals(y(mk0Var.b))) {
        }
        D(mi9Var.getText());
        K();
        TL_iv.PageBlock pageBlock32 = mk0Var.b;
        n = n(pageBlock32);
        mi9 mi9Var22 = this.h;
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
        mi9 mi9Var;
        float f;
        qob textSelectionHelper;
        float f2;
        float f3;
        Canvas canvas3;
        float f4;
        int i;
        mk0 mk0Var = this.y;
        Paint paint = this.a0;
        LinearLayout linearLayout = this.b;
        kqb kqbVar = this.a;
        mi9 mi9Var2 = this.f;
        if (mk0Var != null) {
            TL_iv.PageBlock pageBlock = mk0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                paint.setColor(pqb.v0(pqb.ol, kqbVar));
                int c = l0f.c(this.y);
                int d = l0f.d(this.y);
                int width = getWidth();
                if (c > 0 || d > 0) {
                    int M = gl.M(16.0f) + c;
                    int M2 = gl.M(16.0f) + d;
                    i = sc6.a0 ? M2 : M;
                    int width2 = getWidth();
                    if (!sc6.a0) {
                        M = M2;
                    }
                    width = width2 - M;
                } else {
                    i = 0;
                }
                float M3 = (i > 0 || width < getWidth()) ? gl.M(8.0f) : 0;
                mi9Var = mi9Var2;
                canvas2 = canvas;
                canvas2.drawRoundRect(i, gl.M(7.0f), width, getHeight() - gl.M(7.0f), M3, M3, paint);
            } else {
                mi9Var = mi9Var2;
                if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                    if (this.K == null) {
                        id9 id9Var = new id9(this);
                        this.K = id9Var;
                        id9Var.a(null, null, null, this.a, 1);
                        l0f.a(this.K, kqbVar);
                    }
                    RectF rectF = gl.P;
                    rectF.set(gl.M(16.0f), gl.M(8.0f), getWidth() - gl.M(16.0f), getHeight() - gl.M(8.0f));
                    float floor = (float) Math.floor(kha.U0 / 3.0f);
                    canvas3 = canvas;
                    this.K.c(floor, floor, floor, 1.0f, canvas3, rectF);
                    this.K.f(canvas3, rectF, 1.0f);
                } else {
                    canvas3 = canvas;
                    if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                        if (this.K == null) {
                            id9 id9Var2 = new id9(this);
                            this.K = id9Var2;
                            id9Var2.a(null, null, null, this.a, 1);
                            l0f.a(this.K, kqbVar);
                        }
                        if (this.L == null) {
                            Drawable mutate = getContext().getResources().getDrawable(R.drawable.mini_quote).mutate();
                            this.L = mutate;
                            mutate.setColorFilter(new PorterDuffColorFilter(pqb.v0(pqb.Fi, kqbVar), PorterDuff.Mode.SRC_IN));
                        }
                        Layout layout = mi9Var.getLayout();
                        float width3 = getWidth();
                        if (layout != null && !TextUtils.isEmpty(layout.getText())) {
                            f4 = 0.0f;
                            for (int i2 = 0; i2 < layout.getLineCount(); i2++) {
                                width3 = Math.min(width3, layout.getLineLeft(i2) + mi9Var.getPaddingLeft() + mi9Var.getLeft() + linearLayout.getLeft());
                                f4 = Math.max(f4, layout.getLineRight(i2) + mi9Var.getPaddingLeft() + mi9Var.getLeft() + linearLayout.getLeft());
                            }
                        } else if (mi9Var.getHint() != null) {
                            float measureText = mi9Var.getPaint().measureText(mi9Var.getHint().toString());
                            width3 = Math.min(width3, ((getWidth() - measureText) / 2.0f) + gl.M(2.0f));
                            f4 = Math.max(0.0f, ((getWidth() + measureText) / 2.0f) + gl.M(2.0f));
                        } else {
                            f4 = 0.0f;
                        }
                        mi9 mi9Var3 = this.h;
                        if (mi9Var3.getVisibility() == 0) {
                            Layout layout2 = mi9Var3.getLayout();
                            if (layout2 != null && !TextUtils.isEmpty(layout2.getText())) {
                                for (int i3 = 0; i3 < layout2.getLineCount(); i3++) {
                                    width3 = Math.min(width3, layout2.getLineLeft(i3) + mi9Var3.getPaddingLeft() + mi9Var3.getLeft());
                                    f4 = Math.max(f4, layout2.getLineRight(i3) + mi9Var3.getPaddingLeft() + mi9Var3.getLeft());
                                }
                            } else if (mi9Var3.getHint() != null) {
                                float measureText2 = mi9Var3.getPaint().measureText(mi9Var3.getHint().toString());
                                width3 = Math.min(width3, ((getWidth() - measureText2) / 2.0f) + gl.M(2.0f));
                                f4 = Math.max(f4, ((getWidth() + measureText2) / 2.0f) + gl.M(2.0f));
                            }
                        }
                        if (width3 < f4) {
                            float M4 = width3 - gl.M(30.0f);
                            float M5 = gl.M(30.0f) + f4;
                            float floor2 = (float) Math.floor(kha.U0 / 2.0f);
                            int M6 = gl.M(8.0f);
                            int height = getHeight() - gl.M(8.0f);
                            RectF rectF2 = gl.P;
                            f = 2.0f;
                            rectF2.set(M4, M6, M5, height);
                            this.K.c(floor2, floor2, floor2, 1.0f, canvas3, rectF2);
                            canvas2 = canvas3;
                            canvas2.save();
                            int i4 = (int) M4;
                            this.L.setBounds(gl.M(8.0f) + i4, gl.M(7.0f) + M6, this.L.getIntrinsicWidth() + gl.M(8.0f) + i4, this.L.getIntrinsicHeight() + gl.M(7.0f) + M6);
                            canvas2.scale(-1.0f, -1.0f, this.L.getBounds().centerX(), this.L.getBounds().centerY());
                            this.L.draw(canvas2);
                            canvas2.restore();
                            canvas2.save();
                            int i5 = (int) M5;
                            this.L.setBounds((i5 - gl.M(8.0f)) - this.L.getIntrinsicWidth(), (height - gl.M(7.0f)) - this.L.getIntrinsicHeight(), i5 - gl.M(8.0f), height - gl.M(7.0f));
                            canvas2.scale(1.0f, -1.0f, this.L.getBounds().centerX(), this.L.getBounds().centerY());
                            this.L.draw(canvas2);
                            canvas2.restore();
                            if (this.W) {
                                float width4 = getWidth();
                                float height2 = getHeight();
                                Layout layout3 = mi9Var.getLayout();
                                if (layout3 != null) {
                                    f2 = 0.0f;
                                    f3 = 0.0f;
                                    for (int i6 = 0; i6 < layout3.getLineCount(); i6++) {
                                        height2 = Math.min(height2, layout3.getLineTop(i6) + mi9Var.getPaddingTop() + getPaddingTop());
                                        width4 = Math.min(width4, layout3.getLineLeft(i6) + mi9Var.getPaddingLeft() + mi9Var.getLeft() + linearLayout.getLeft());
                                        f2 = Math.max(f2, layout3.getLineRight(i6) + mi9Var.getPaddingLeft() + mi9Var.getLeft() + linearLayout.getLeft());
                                        f3 = Math.max(height2, layout3.getLineBottom(i6) + mi9Var.getPaddingTop() + getPaddingTop());
                                    }
                                } else {
                                    f2 = 0.0f;
                                    f3 = 0.0f;
                                }
                                if (width4 < f2 && height2 < f3) {
                                    float M7 = width4 - gl.M(4.0f);
                                    paint.setColor(pqb.p1(0.05f, pqb.v0(pqb.G6, kqbVar)));
                                    canvas2.drawRoundRect(M7, height2 - gl.M(f), f2 + gl.M(4.0f), f3 + gl.M(f), gl.M(4.0f), gl.M(4.0f), paint);
                                }
                            }
                            po9 po9Var = this.E;
                            textSelectionHelper = po9Var == null ? ((hk9) po9Var).a.getTextSelectionHelper() : null;
                            if (textSelectionHelper != null) {
                                ArrayList arrayList = this.r;
                                arrayList.clear();
                                k(arrayList);
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    apb apbVar = (apb) arrayList.get(i7);
                                    canvas2.save();
                                    canvas2.translate(apbVar.getX(), apbVar.getY());
                                    textSelectionHelper.Y(canvas2, this, i7);
                                    canvas2.restore();
                                }
                            }
                            super.dispatchDraw(canvas);
                            if (m()) {
                                return;
                            }
                            if (this.M == null) {
                                this.M = new vc4(this);
                            }
                            TL_iv.pageBlockBlockquote pageblockblockquote = (TL_iv.pageBlockBlockquote) this.y.b;
                            int v0 = pqb.v0(pqb.Fi, kqbVar);
                            int M8 = gl.M(3.333f);
                            this.M.c(canvas2, this.N, uv6.x(16.0f, getWidth(), M8), uv6.x(8.0f, getHeight(), M8), v0, pageblockblockquote.collapsed, i());
                            return;
                        }
                    }
                }
                canvas2 = canvas3;
            }
        } else {
            canvas2 = canvas;
            mi9Var = mi9Var2;
        }
        f = 2.0f;
        if (this.W) {
        }
        po9 po9Var2 = this.E;
        if (po9Var2 == null) {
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
                        po9 po9Var = this.E;
                        if (po9Var != null) {
                            xk9 xk9Var = ((hk9) po9Var).a;
                            kj9 kj9Var = xk9Var.R3;
                            if (kj9Var != null) {
                                kj9Var.g();
                            }
                            xk9Var.p3.onContentChanged();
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
            mi9 mi9Var = this.h;
            if (mi9Var.getVisibility() == 0 && (layout = mi9Var.getLayout()) != null && layout.getLineCount() > 0) {
                if (this.M == null) {
                    this.M = new vc4(this);
                }
                int lineCount = layout.getLineCount() - 1;
                int measuredHeight = this.b.getMeasuredHeight() + getPaddingTop();
                float lineRight = layout.getLineRight(lineCount) + mi9Var.getPaddingLeft() + getPaddingLeft();
                float lineTop = layout.getLineTop(lineCount) + mi9Var.getPaddingTop() + measuredHeight;
                float lineBottom = layout.getLineBottom(lineCount) + mi9Var.getPaddingTop() + measuredHeight;
                int M = gl.M(3.333f);
                float x = uv6.x(16.0f, i, M);
                this.M.getClass();
                float M2 = x - ((gl.M(23.66f) + r6.a) + (gl.M(3.333f) << 1));
                this.M.getClass();
                int i3 = i2 - M;
                float M3 = i3 - gl.M(17.66f);
                float f = i3;
                boolean z = lineRight > M2;
                boolean z2 = lineBottom > M3 && lineTop < f;
                if (z && z2) {
                    return (int) Math.ceil(Math.max(0.0f, (((lineBottom + gl.M(4.0f)) + r9) + M) - i2));
                }
            }
        }
        return 0;
    }

    public final void f() {
        mk0 mk0Var = this.y;
        if (mk0Var != null) {
            g(mk0Var.b);
        }
        mi9 mi9Var = this.h;
        if (mi9Var.getVisibility() != 0) {
            mi9Var.setVisibility(0);
            requestLayout();
        }
        mi9Var.O();
        mi9Var.setSelection(mi9Var.length());
    }

    public mi9 getAuthorEditText() {
        return this.h;
    }

    public mi9 getEditText() {
        return this.f;
    }

    public mk0 getRow() {
        return this.y;
    }

    public hn4 getStyleDelegate() {
        return this.f;
    }

    public final boolean i() {
        Layout layout;
        return m() && (layout = this.f.getLayout()) != null && layout.getLineCount() > 3;
    }

    @Override // pob
    public final void k(ArrayList arrayList) {
        Layout layout;
        mi9 mi9Var = this.f;
        Layout layout2 = mi9Var.getLayout();
        if (layout2 != null) {
            LinearLayout linearLayout = this.b;
            arrayList.add(new un9(layout2, mi9Var.getPaddingLeft() + mi9Var.getLeft() + linearLayout.getLeft(), mi9Var.getPaddingTop() + mi9Var.getTop() + linearLayout.getTop(), (byte) 1));
        }
        mi9 mi9Var2 = this.h;
        if (mi9Var2.getVisibility() != 0 || (layout = mi9Var2.getLayout()) == null) {
            return;
        }
        arrayList.add(new un9(layout, mi9Var2.getPaddingLeft() + mi9Var2.getLeft(), mi9Var2.getPaddingTop() + mi9Var2.getTop(), (byte) 2));
    }

    public final boolean l() {
        return this.h.getVisibility() == 0;
    }

    public final boolean m() {
        mk0 mk0Var = this.y;
        return mk0Var != null && (mk0Var.b instanceof TL_iv.pageBlockBlockquote);
    }

    public final void o(boolean z) {
        po9 po9Var;
        this.f.setHint(getHint());
        if (z || (po9Var = this.E) == null) {
            return;
        }
        ((hk9) po9Var).a.p3.b(this, null);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        H();
        mi9 mi9Var = this.h;
        if (mi9Var.getVisibility() == 8) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        LinearLayout linearLayout = this.b;
        linearLayout.layout(paddingLeft, paddingTop, linearLayout.getMeasuredWidth() + paddingLeft, linearLayout.getMeasuredHeight() + paddingTop);
        int measuredHeight = linearLayout.getMeasuredHeight() + paddingTop;
        mi9Var.layout(paddingLeft, measuredHeight, mi9Var.getMeasuredWidth() + paddingLeft, mi9Var.getMeasuredHeight() + measuredHeight);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        F();
        int size = View.MeasureSpec.getSize(i);
        mi9 mi9Var = this.h;
        if (mi9Var.getVisibility() == 8) {
            this.P = 0;
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
            return;
        }
        int max = Math.max(0, (size - getPaddingLeft()) - getPaddingRight());
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30);
        LinearLayout linearLayout = this.b;
        linearLayout.measure(makeMeasureSpec, 0);
        mi9Var.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30), 0);
        int paddingBottom = getPaddingBottom() + mi9Var.getMeasuredHeight() + linearLayout.getMeasuredHeight() + getPaddingTop();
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

    @Override // hqb
    public final void updateColors() {
        try {
            I();
            if (getBackground() instanceof dj9) {
                ((dj9) getBackground()).a(pqb.v0(pqb.d6, this.a));
                invalidate();
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public final void v() {
        mk0 mk0Var = this.y;
        if (mk0Var == null || !n(mk0Var.b)) {
            return;
        }
        TL_iv.PageBlock pageBlock = this.y.b;
        TL_iv.RichText f = uo9.f(this.h.getText());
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
        vc4 vc4Var = this.M;
        if (vc4Var != null) {
            return drawable == ((gn) vc4Var.e) || drawable == ((w39) vc4Var.f);
        }
        return false;
    }

    public final void w() {
        mk0 mk0Var = this.y;
        if (mk0Var != null) {
            b(mk0Var.b, this.f.getText());
        }
    }
}
