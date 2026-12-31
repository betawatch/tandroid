// default package

import android.os.Build;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.URLSpan;
import android.text.style.UnderlineSpan;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class px2 {
    public static SpannableStringBuilder a(String str) {
        try {
            byte b = 16;
            Spanned fromHtml = Build.VERSION.SDK_INT >= 24 ? Html.fromHtml("<inject>" + str + "</inject>", 63, null, new nx2(new wii(b))) : Html.fromHtml("<inject>" + str + "</inject>", null, new nx2(new wii(b)));
            if (fromHtml == null) {
                return null;
            }
            Object[] spans = fromHtml.getSpans(0, fromHtml.length(), Object.class);
            ArrayList arrayList = new ArrayList(spans.length);
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : spans) {
                int spanStart = fromHtml.getSpanStart(obj);
                int spanEnd = fromHtml.getSpanEnd(obj);
                if (obj instanceof StyleSpan) {
                    int style = ((StyleSpan) obj).getStyle();
                    if ((style & 1) > 0) {
                        jec jecVar = new jec();
                        jecVar.offset = spanStart;
                        jecVar.length = spanEnd - spanStart;
                        arrayList.add(jecVar);
                    }
                    if ((style & 2) > 0) {
                        uec uecVar = new uec();
                        uecVar.offset = spanStart;
                        uecVar.length = spanEnd - spanStart;
                        arrayList.add(uecVar);
                    }
                } else if (obj instanceof UnderlineSpan) {
                    dfc dfcVar = new dfc();
                    dfcVar.offset = spanStart;
                    dfcVar.length = spanEnd - spanStart;
                    arrayList.add(dfcVar);
                } else if (obj instanceof StrikethroughSpan) {
                    afc afcVar = new afc();
                    afcVar.offset = spanStart;
                    afcVar.length = spanEnd - spanStart;
                    arrayList.add(afcVar);
                } else if (obj instanceof ox2) {
                    ox2 ox2Var = (ox2) obj;
                    byte b2 = ox2Var.a;
                    if (b2 == 0) {
                        zec zecVar = new zec();
                        zecVar.offset = spanStart;
                        zecVar.length = spanEnd - spanStart;
                        arrayList.add(zecVar);
                    } else if (b2 == 1) {
                        if (TextUtils.isEmpty(ox2Var.b)) {
                            yec yecVar = new yec();
                            yecVar.offset = spanStart;
                            yecVar.length = spanEnd - spanStart;
                            arrayList.add(yecVar);
                        } else {
                            arrayList2.add(ox2Var);
                        }
                    } else if (b2 == 2 || b2 == 3) {
                        arrayList3.add(ox2Var);
                    }
                } else if (obj instanceof pn) {
                    nec necVar = new nec();
                    pn pnVar = (pn) obj;
                    necVar.document_id = pnVar.documentId;
                    necVar.document = pnVar.document;
                    necVar.offset = spanStart;
                    necVar.length = spanEnd - spanStart;
                    arrayList.add(necVar);
                }
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fromHtml.toString());
            cw6.j(arrayList, spannableStringBuilder, spannableStringBuilder, -1);
            for (Object obj2 : spans) {
                if (obj2 instanceof URLSpan) {
                    int spanStart2 = fromHtml.getSpanStart(obj2);
                    int spanEnd2 = fromHtml.getSpanEnd(obj2);
                    String charSequence = fromHtml.subSequence(spanStart2, spanEnd2).toString();
                    String url = ((URLSpan) obj2).getURL();
                    if (charSequence.equals(url)) {
                        spannableStringBuilder.setSpan(new URLSpan(url), spanStart2, spanEnd2, 33);
                    } else {
                        spannableStringBuilder.setSpan(new gff(url, null), spanStart2, spanEnd2, 33);
                    }
                }
            }
            cw6.a(arrayList, spannableStringBuilder, null);
            for (int i = 0; i < arrayList2.size(); i++) {
                ox2 ox2Var2 = (ox2) arrayList2.get(i);
                int spanStart3 = fromHtml.getSpanStart(ox2Var2);
                int spanEnd3 = fromHtml.getSpanEnd(ox2Var2);
                spannableStringBuilder.setSpan(new qk2(ox2Var2.b, spannableStringBuilder.subSequence(spanStart3, spanEnd3).toString(), true), spanStart3, spanEnd3, 33);
            }
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                ox2 ox2Var3 = (ox2) arrayList3.get(i2);
                q69.e(spannableStringBuilder, fromHtml.getSpanStart(ox2Var3), fromHtml.getSpanEnd(ox2Var3), ox2Var3.a == 3);
            }
            return spannableStringBuilder;
        } catch (Exception e) {
            qe4.e("Html.fromHtml", e);
            return null;
        }
    }
}
