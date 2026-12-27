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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class l2a implements iw9 {
    public final /* synthetic */ q2a a;

    public l2a(q2a q2aVar) {
        this.a = q2aVar;
    }

    @Override // iw9
    public final void G(jw9 jw9Var, int i, int i2) {
        n2a n2aVar;
        hod textSelectionHelper;
        q2a q2aVar = this.a;
        if (q2aVar.J || i == i2 || (n2aVar = q2aVar.H) == null || (textSelectionHelper = ((ey9) n2aVar).a.getTextSelectionHelper()) == null) {
            return;
        }
        q2aVar.post(new z11((Object) this, (Object) jw9Var, i2, (Object) textSelectionHelper, i, (byte) 6));
    }

    @Override // iw9
    public final void H1(jw9 jw9Var) {
        int length;
        Spanned spanned;
        boolean z;
        boolean z2;
        byte b;
        int i;
        jw9 editText;
        Editable text;
        q2a q2aVar = this.a;
        if (q2aVar.H == null || q2aVar.y == null) {
            return;
        }
        String obj = jw9Var.getText().toString();
        ((ey9) q2aVar.H).a.s3.q(q2aVar, null);
        String E = q2a.E(obj);
        byte b2 = 0;
        if (E != null) {
            ArrayList a = rv9.a(E);
            if (!a.isEmpty()) {
                q2aVar.C((rv9) a.get(0));
                return;
            }
        }
        int p = q2a.p(jw9Var.getText().toString());
        if (p != 0) {
            ((ey9) q2aVar.H).c(q2aVar.y, p);
            return;
        }
        p2a q = q2a.q(q2aVar.y, jw9Var.getText().toString());
        if (q != null) {
            ((ey9) q2aVar.H).d(q2aVar.y, q.a, q.b, q.c, q.d, q.e);
            return;
        }
        if ((q2aVar.y.b instanceof TL_iv.pageBlockPullquote) && q2aVar.f.length() > 0) {
            q2aVar.f();
            return;
        }
        n2a n2aVar = q2aVar.H;
        jn0 jn0Var = q2aVar.y;
        uy9 uy9Var = ((ey9) n2aVar).a;
        ArrayList arrayList = uy9Var.A4;
        kce kceVar = uy9Var.j3;
        ArrayList arrayList2 = uy9Var.w3;
        int indexOf = arrayList2.indexOf(jn0Var);
        if (indexOf >= 0) {
            jx9 jx9Var = uy9Var.U3;
            if (jx9Var != null) {
                jx9Var.d();
            }
            View L1 = uy9Var.L1(jn0Var);
            boolean z3 = L1 instanceof q2a;
            if (z3) {
                jw9 editText2 = ((q2a) L1).getEditText();
                Spanned text2 = editText2.getText();
                length = editText2.getSelectionEnd();
                spanned = text2;
            } else {
                SpannableStringBuilder z4 = q2a.z(jn0Var.b);
                length = z4.length();
                spanned = z4;
            }
            if (length < 0 || length > spanned.length()) {
                length = spanned.length();
            }
            if (spanned.length() == 0) {
                if (!jn0Var.k.isEmpty()) {
                    ArrayList arrayList3 = jn0Var.k;
                    arrayList3.remove(arrayList3.size() - 1);
                    uy9Var.C4();
                    kceVar.O(false);
                    jx9 jx9Var2 = uy9Var.U3;
                    if (jx9Var2 != null) {
                        jx9Var2.h();
                    }
                    uy9Var.post(new qx9(uy9Var, jn0Var, (byte) 27));
                    return;
                }
                if (jn0Var.c > 0) {
                    uy9Var.y2(indexOf);
                    uy9Var.C4();
                    kceVar.O(false);
                    jx9 jx9Var3 = uy9Var.U3;
                    if (jx9Var3 != null) {
                        jx9Var3.h();
                    }
                    uy9Var.post(new qx9(uy9Var, jn0Var, (byte) 28));
                    return;
                }
            }
            CharSequence subSequence = spanned.subSequence(0, length);
            CharSequence subSequence2 = spanned.subSequence(length, spanned.length());
            TL_iv.PageBlock pageBlock = jn0Var.b;
            ArrayList arrayList4 = jn0Var.k;
            if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                long a2 = tv9.a();
                TL_iv.RichText richText = ((TL_iv.pageBlockBlockquote) jn0Var.b).caption;
                if (richText == null || (richText instanceof TL_iv.textEmpty)) {
                    z = true;
                } else {
                    z = true;
                    uy9Var.x3.put(Long.valueOf(a2), richText);
                }
                arrayList4.add(Long.valueOf(a2));
                pageBlock = new TL_iv.pageBlockParagraph();
                jn0Var.b = pageBlock;
                z2 = z;
            } else {
                z = true;
                z2 = false;
            }
            q2a.b(pageBlock, subSequence);
            TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
            q2a.b(pageblockparagraph, subSequence2);
            int i2 = jn0Var.d;
            if (i2 > 0) {
                i2++;
            }
            jn0 jn0Var2 = new jn0(pageblockparagraph, jn0Var.c, i2);
            jn0Var2.e = jn0Var.e;
            jn0Var2.k.addAll(arrayList4);
            int i3 = indexOf + 1;
            arrayList2.add(i3, jn0Var2);
            uy9Var.C4();
            if (z2) {
                kceVar.O(false);
                jx9 jx9Var4 = uy9Var.U3;
                if (jx9Var4 != null) {
                    jx9Var4.h();
                }
                uy9Var.post(new qx9(uy9Var, jn0Var2, (byte) 29));
                return;
            }
            if (z3 && (text = (editText = ((q2a) L1).getEditText()).getText()) != null && length >= 0 && length < text.length()) {
                editText.m2 = z;
                text.delete(length, text.length());
                editText.m2 = false;
            }
            kceVar.T();
            uy9Var.z4(i3);
            int indexOf2 = arrayList.indexOf(jn0Var2);
            if (indexOf2 < 0) {
                kceVar.f();
            } else {
                zn9 itemAnimator = uy9Var.getItemAnimator();
                uy9Var.setItemAnimator(null);
                kceVar.i(indexOf2);
                if (jn0Var.d <= 0 || (i = indexOf2 + 1) >= arrayList.size()) {
                    b = 1;
                } else {
                    b = 1;
                    kceVar.m(i, (arrayList.size() - indexOf2) - 1);
                }
                uy9Var.post(new rx9(uy9Var, itemAnimator, b));
            }
            jx9 jx9Var5 = uy9Var.U3;
            if (jx9Var5 != null) {
                jx9Var5.h();
            }
            uy9Var.post(new zx9(uy9Var, jn0Var2, b2));
        }
    }

    @Override // iw9
    public final boolean M(jw9 jw9Var) {
        jn0 jn0Var;
        ClipData primaryClip;
        int indexOf;
        q2a q2aVar = this.a;
        n2a n2aVar = q2aVar.H;
        if (n2aVar != null && (jn0Var = q2aVar.y) != null) {
            uy9 uy9Var = ((ey9) n2aVar).a;
            ClipboardManager clipboardManager = (ClipboardManager) uy9Var.getContext().getSystemService("clipboard");
            if (clipboardManager != null && clipboardManager.hasPrimaryClip() && (primaryClip = clipboardManager.getPrimaryClip()) != null && primaryClip.getItemCount() != 0 && primaryClip.getDescription() != null && primaryClip.getDescription().hasMimeType("text/html")) {
                try {
                    String htmlText = primaryClip.getItemAt(0).getHtmlText();
                    if (!TextUtils.isEmpty(htmlText)) {
                        HashMap hashMap = new HashMap();
                        try {
                            ArrayList G4 = uy9Var.G4(bz9.z(htmlText, hashMap));
                            if (!G4.isEmpty() && ((G4.size() != 1 || !uy9.K3((jn0) G4.get(0))) && (indexOf = uy9Var.w3.indexOf(jn0Var)) >= 0)) {
                                int max = Math.max(0, Math.min(jw9Var.getSelectionStart(), jw9Var.getSelectionEnd()));
                                boolean U4 = uy9Var.U4(indexOf, indexOf, max, Math.max(max, Math.max(jw9Var.getSelectionStart(), jw9Var.getSelectionEnd())), G4);
                                if (U4 && !hashMap.isEmpty()) {
                                    uy9Var.x3.putAll(hashMap);
                                }
                                return U4;
                            }
                        } catch (Exception e) {
                            lk4.g(e, true);
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
        return false;
    }

    @Override // iw9
    public final boolean Q1(boolean z) {
        jn0 jn0Var;
        q2a q2aVar = this.a;
        n2a n2aVar = q2aVar.H;
        if (n2aVar == null || (jn0Var = q2aVar.y) == null) {
            return false;
        }
        return ((ey9) n2aVar).a.e4(jn0Var, z);
    }

    @Override // iw9
    public final void Z0(CharSequence charSequence) {
        n2a n2aVar = this.a.H;
        if (n2aVar != null) {
            ey9 ey9Var = (ey9) n2aVar;
            if (charSequence == null || charSequence.length() <= 0) {
                return;
            }
            ey9Var.a.D4(charSequence.toString());
        }
    }

    @Override // iw9
    public final void e(jw9 jw9Var) {
        n2a n2aVar = this.a.H;
        if (n2aVar != null) {
            uy9 uy9Var = ((ey9) n2aVar).a;
            uy9Var.r4(jw9Var);
            uy9Var.s3.Y(jw9Var, true);
        }
    }

    @Override // iw9
    public final boolean p() {
        q2a q2aVar = this.a;
        n2a n2aVar = q2aVar.H;
        if (n2aVar == null || q2aVar.y == null) {
            return false;
        }
        return ((ey9) n2aVar).a.e5();
    }

    @Override // iw9
    public final void v(int i, int i2) {
        jx9 jx9Var;
        q2a q2aVar = this.a;
        n2a n2aVar = q2aVar.H;
        if (n2aVar == null || q2aVar.y == null || (jx9Var = ((ey9) n2aVar).a.U3) == null) {
            return;
        }
        jx9Var.f(i, i2);
    }

    @Override // iw9
    public final boolean v0(jw9 jw9Var) {
        jn0 jn0Var;
        q2a q2aVar = this.a;
        n2a n2aVar = q2aVar.H;
        if (n2aVar == null || (jn0Var = q2aVar.y) == null) {
            return false;
        }
        return ((ey9) n2aVar).a.d4(jn0Var, false);
    }

    @Override // iw9
    public final void w0() {
        jn0 jn0Var;
        q2a q2aVar = this.a;
        n2a n2aVar = q2aVar.H;
        if (n2aVar == null || (jn0Var = q2aVar.y) == null) {
            return;
        }
        ((ey9) n2aVar).a.d4(jn0Var, true);
    }

    @Override // iw9
    public final void y1(Editable editable) {
        jn0 jn0Var;
        q2a q2aVar = this.a;
        if (q2aVar.y != null) {
            q2aVar.D(editable);
            q2aVar.K();
            q2a.b(q2aVar.y.b, editable);
            q2aVar.B();
            q2aVar.G();
            int i = 0;
            if (q2aVar.m() && !q2aVar.j()) {
                ((TL_iv.pageBlockBlockquote) q2aVar.y.b).collapsed = false;
            }
            q2aVar.H();
            n2a n2aVar = q2aVar.H;
            if (n2aVar != null) {
                uy9 uy9Var = ((ey9) n2aVar).a;
                jx9 jx9Var = uy9Var.U3;
                if (jx9Var != null) {
                    jx9Var.g();
                }
                uy9Var.s3.onContentChanged();
            }
            n2a n2aVar2 = q2aVar.H;
            if (n2aVar2 != null) {
                ((ey9) n2aVar2).a.s3.q(q2aVar, q2a.E(editable.toString()));
            }
            String obj = editable.toString();
            jn0 jn0Var2 = q2aVar.y;
            if (jn0Var2 != null && obj != null && jn0Var2.c == 0 && (jn0Var2.b instanceof TL_iv.pageBlockParagraph) && obj.equals("> ")) {
                i = 6;
            }
            if (i == 0 || q2aVar.H == null) {
                p2a r = q2a.r(q2aVar.y, editable.toString());
                if (r != null && q2aVar.H != null) {
                    q2aVar.post(new dg9(this, q2aVar.y, r, (byte) 10));
                }
            } else {
                q2aVar.post(new bk4((Object) this, (Object) q2aVar.y, i, (byte) 14));
            }
            if (q2aVar.c0 || ((jn0Var = q2aVar.y) != null && (jn0Var.b instanceof TL_iv.pageBlockPullquote))) {
                q2aVar.invalidate();
            }
        }
    }
}
