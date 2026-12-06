// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class ft9 implements dn9 {
    public final /* synthetic */ kt9 a;

    public ft9(kt9 kt9Var) {
        this.a = kt9Var;
    }

    @Override // dn9
    public final boolean E(en9 en9Var) {
        ql0 ql0Var;
        kt9 kt9Var = this.a;
        ht9 ht9Var = kt9Var.E;
        if (ht9Var == null || (ql0Var = kt9Var.y) == null) {
            return false;
        }
        return ((yo9) ht9Var).a.b4(ql0Var, false);
    }

    @Override // dn9
    public final void F() {
        ql0 ql0Var;
        kt9 kt9Var = this.a;
        ht9 ht9Var = kt9Var.E;
        if (ht9Var == null || (ql0Var = kt9Var.y) == null) {
            return;
        }
        ((yo9) ht9Var).a.b4(ql0Var, true);
    }

    @Override // dn9
    public final void J(CharSequence charSequence) {
        ht9 ht9Var = this.a.E;
        if (ht9Var != null) {
            yo9 yo9Var = (yo9) ht9Var;
            if (charSequence == null || charSequence.length() <= 0) {
                return;
            }
            yo9Var.a.B4(charSequence.toString());
        }
    }

    @Override // dn9
    public final void M(Editable editable) {
        ql0 ql0Var;
        kt9 kt9Var = this.a;
        if (kt9Var.y != null) {
            kt9Var.D(editable);
            kt9Var.K();
            kt9.b(kt9Var.y.b, editable);
            kt9Var.B();
            kt9Var.G();
            byte b = 0;
            if (kt9Var.m() && !kt9Var.i()) {
                ((TL_iv.pageBlockBlockquote) kt9Var.y.b).collapsed = false;
            }
            kt9Var.H();
            ht9 ht9Var = kt9Var.E;
            if (ht9Var != null) {
                op9 op9Var = ((yo9) ht9Var).a;
                co9 co9Var = op9Var.S3;
                if (co9Var != null) {
                    co9Var.g();
                }
                op9Var.q3.onContentChanged();
            }
            ht9 ht9Var2 = kt9Var.E;
            if (ht9Var2 != null) {
                ((yo9) ht9Var2).a.q3.b(kt9Var, kt9.E(editable.toString()));
            }
            String obj = editable.toString();
            ql0 ql0Var2 = kt9Var.y;
            int i = (ql0Var2 != null && obj != null && ql0Var2.c == 0 && (ql0Var2.b instanceof TL_iv.pageBlockParagraph) && obj.equals("> ")) ? 6 : 0;
            if (i == 0 || kt9Var.E == null) {
                jt9 r = kt9.r(kt9Var.y, editable.toString());
                if (r != null && kt9Var.E != null) {
                    kt9Var.post(new et9(this, kt9Var.y, r, b));
                }
            } else {
                kt9Var.post(new ye4((Object) this, (Object) kt9Var.y, i, (byte) 14));
            }
            if (kt9Var.W || ((ql0Var = kt9Var.y) != null && (ql0Var.b instanceof TL_iv.pageBlockPullquote))) {
                kt9Var.invalidate();
            }
        }
    }

    @Override // dn9
    public final void P(en9 en9Var) {
        int length;
        Spanned spanned;
        boolean z;
        boolean z2;
        byte b;
        int i;
        en9 editText;
        Editable text;
        kt9 kt9Var = this.a;
        if (kt9Var.E == null || kt9Var.y == null) {
            return;
        }
        String obj = en9Var.getText().toString();
        ((yo9) kt9Var.E).a.q3.b(kt9Var, null);
        String E = kt9.E(obj);
        byte b2 = 0;
        if (E != null) {
            ArrayList a = mm9.a(E);
            if (!a.isEmpty()) {
                kt9Var.C((mm9) a.get(0));
                return;
            }
        }
        int p = kt9.p(en9Var.getText().toString());
        if (p != 0) {
            ((yo9) kt9Var.E).c(kt9Var.y, p);
            return;
        }
        jt9 q = kt9.q(kt9Var.y, en9Var.getText().toString());
        if (q != null) {
            ((yo9) kt9Var.E).d(kt9Var.y, q.a, q.b, q.c, q.d, q.e);
            return;
        }
        if ((kt9Var.y.b instanceof TL_iv.pageBlockPullquote) && kt9Var.f.length() > 0) {
            kt9Var.f();
            return;
        }
        ht9 ht9Var = kt9Var.E;
        ql0 ql0Var = kt9Var.y;
        op9 op9Var = ((yo9) ht9Var).a;
        ArrayList arrayList = op9Var.y4;
        hhc hhcVar = op9Var.h3;
        ArrayList arrayList2 = op9Var.u3;
        int indexOf = arrayList2.indexOf(ql0Var);
        if (indexOf >= 0) {
            co9 co9Var = op9Var.S3;
            if (co9Var != null) {
                co9Var.d();
            }
            View J1 = op9Var.J1(ql0Var);
            boolean z3 = J1 instanceof kt9;
            if (z3) {
                en9 editText2 = ((kt9) J1).getEditText();
                Spanned text2 = editText2.getText();
                length = editText2.getSelectionEnd();
                spanned = text2;
            } else {
                SpannableStringBuilder z4 = kt9.z(ql0Var.b);
                length = z4.length();
                spanned = z4;
            }
            if (length < 0 || length > spanned.length()) {
                length = spanned.length();
            }
            if (spanned.length() == 0) {
                if (!ql0Var.k.isEmpty()) {
                    ArrayList arrayList3 = ql0Var.k;
                    arrayList3.remove(arrayList3.size() - 1);
                    op9Var.A4();
                    hhcVar.O(false);
                    co9 co9Var2 = op9Var.S3;
                    if (co9Var2 != null) {
                        co9Var2.h();
                    }
                    op9Var.post(new jo9(op9Var, ql0Var, (byte) 27));
                    return;
                }
                if (ql0Var.c > 0) {
                    op9Var.w2(indexOf);
                    op9Var.A4();
                    hhcVar.O(false);
                    co9 co9Var3 = op9Var.S3;
                    if (co9Var3 != null) {
                        co9Var3.h();
                    }
                    op9Var.post(new jo9(op9Var, ql0Var, (byte) 28));
                    return;
                }
            }
            CharSequence subSequence = spanned.subSequence(0, length);
            CharSequence subSequence2 = spanned.subSequence(length, spanned.length());
            TL_iv.PageBlock pageBlock = ql0Var.b;
            ArrayList arrayList4 = ql0Var.k;
            if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                long a2 = om9.a();
                TL_iv.RichText richText = ((TL_iv.pageBlockBlockquote) ql0Var.b).caption;
                if (richText == null || (richText instanceof TL_iv.textEmpty)) {
                    z = true;
                } else {
                    z = true;
                    op9Var.v3.put(Long.valueOf(a2), richText);
                }
                arrayList4.add(Long.valueOf(a2));
                pageBlock = new TL_iv.pageBlockParagraph();
                ql0Var.b = pageBlock;
                z2 = z;
            } else {
                z = true;
                z2 = false;
            }
            kt9.b(pageBlock, subSequence);
            TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
            kt9.b(pageblockparagraph, subSequence2);
            int i2 = ql0Var.d;
            if (i2 > 0) {
                i2++;
            }
            ql0 ql0Var2 = new ql0(pageblockparagraph, ql0Var.c, i2);
            ql0Var2.e = ql0Var.e;
            ql0Var2.k.addAll(arrayList4);
            int i3 = indexOf + 1;
            arrayList2.add(i3, ql0Var2);
            op9Var.A4();
            if (z2) {
                hhcVar.O(false);
                co9 co9Var4 = op9Var.S3;
                if (co9Var4 != null) {
                    co9Var4.h();
                }
                op9Var.post(new jo9(op9Var, ql0Var2, (byte) 29));
                return;
            }
            if (z3 && (text = (editText = ((kt9) J1).getEditText()).getText()) != null && length >= 0 && length < text.length()) {
                editText.j2 = z;
                text.delete(length, text.length());
                editText.j2 = false;
            }
            hhcVar.T();
            op9Var.x4(i3);
            int indexOf2 = arrayList.indexOf(ql0Var2);
            if (indexOf2 < 0) {
                hhcVar.f();
            } else {
                ne9 itemAnimator = op9Var.getItemAnimator();
                op9Var.setItemAnimator(null);
                hhcVar.i(indexOf2);
                if (ql0Var.d <= 0 || (i = indexOf2 + 1) >= arrayList.size()) {
                    b = 1;
                } else {
                    b = 1;
                    hhcVar.m(i, (arrayList.size() - indexOf2) - 1);
                }
                op9Var.post(new ko9(op9Var, itemAnimator, b));
            }
            co9 co9Var5 = op9Var.S3;
            if (co9Var5 != null) {
                co9Var5.h();
            }
            op9Var.post(new so9(op9Var, ql0Var2, b2));
        }
    }

    @Override // dn9
    public final boolean R(boolean z) {
        ql0 ql0Var;
        kt9 kt9Var = this.a;
        ht9 ht9Var = kt9Var.E;
        if (ht9Var == null || (ql0Var = kt9Var.y) == null) {
            return false;
        }
        return ((yo9) ht9Var).a.c4(ql0Var, z);
    }

    @Override // dn9
    public final void d(en9 en9Var) {
        ht9 ht9Var = this.a.E;
        if (ht9Var != null) {
            op9 op9Var = ((yo9) ht9Var).a;
            op9Var.p4(en9Var);
            op9Var.q3.k(en9Var, true);
        }
    }

    @Override // dn9
    public final boolean i() {
        kt9 kt9Var = this.a;
        ht9 ht9Var = kt9Var.E;
        if (ht9Var == null || kt9Var.y == null) {
            return false;
        }
        return ((yo9) ht9Var).a.c5();
    }

    @Override // dn9
    public final void m(int i, int i2) {
        co9 co9Var;
        kt9 kt9Var = this.a;
        ht9 ht9Var = kt9Var.E;
        if (ht9Var == null || kt9Var.y == null || (co9Var = ((yo9) ht9Var).a.S3) == null) {
            return;
        }
        co9Var.f(i, i2);
    }

    @Override // dn9
    public final void q(en9 en9Var, int i, int i2) {
        ht9 ht9Var;
        ttb textSelectionHelper;
        kt9 kt9Var = this.a;
        if (kt9Var.G || i == i2 || (ht9Var = kt9Var.E) == null || (textSelectionHelper = ((yo9) ht9Var).a.getTextSelectionHelper()) == null) {
            return;
        }
        kt9Var.post(new l01(this, en9Var, i2, textSelectionHelper, i, (byte) 6));
    }

    @Override // dn9
    public final boolean w(en9 en9Var) {
        ql0 ql0Var;
        ClipData primaryClip;
        int indexOf;
        kt9 kt9Var = this.a;
        ht9 ht9Var = kt9Var.E;
        if (ht9Var != null && (ql0Var = kt9Var.y) != null) {
            op9 op9Var = ((yo9) ht9Var).a;
            ClipboardManager clipboardManager = (ClipboardManager) op9Var.getContext().getSystemService("clipboard");
            if (clipboardManager != null && clipboardManager.hasPrimaryClip() && (primaryClip = clipboardManager.getPrimaryClip()) != null && primaryClip.getItemCount() != 0 && primaryClip.getDescription() != null && primaryClip.getDescription().hasMimeType("text/html")) {
                try {
                    String htmlText = primaryClip.getItemAt(0).getHtmlText();
                    if (!TextUtils.isEmpty(htmlText)) {
                        HashMap hashMap = new HashMap();
                        try {
                            ArrayList E4 = op9Var.E4(vp9.z(htmlText, hashMap));
                            if (!E4.isEmpty() && ((E4.size() != 1 || !op9.I3((ql0) E4.get(0))) && (indexOf = op9Var.u3.indexOf(ql0Var)) >= 0)) {
                                int max = Math.max(0, Math.min(en9Var.getSelectionStart(), en9Var.getSelectionEnd()));
                                boolean S4 = op9Var.S4(indexOf, indexOf, max, Math.max(max, Math.max(en9Var.getSelectionStart(), en9Var.getSelectionEnd())), E4);
                                if (S4 && !hashMap.isEmpty()) {
                                    op9Var.v3.putAll(hashMap);
                                }
                                return S4;
                            }
                        } catch (Exception e) {
                            if4.g(e, true);
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
        return false;
    }
}
