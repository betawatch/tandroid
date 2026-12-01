// default package

import android.text.Spanned;
import android.text.TextUtils;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public abstract class l63 {
    public static void a(wrb wrbVar, StringBuilder sb) {
        if (wrbVar != null) {
            if ((wrbVar.a & 768) > 0) {
                sb.append("<spoiler>");
            }
            if ((wrbVar.a & 1) > 0) {
                sb.append("<b>");
            }
            if ((wrbVar.a & 2) > 0) {
                sb.append("<i>");
            }
            if ((wrbVar.a & 16) > 0) {
                sb.append("<u>");
            }
            if ((wrbVar.a & 8) > 0) {
                sb.append("<s>");
            }
            if ((wrbVar.a & 4) > 0) {
                sb.append("<code>");
            }
            if ((wrbVar.a & 128) <= 0 || wrbVar.d == null) {
                return;
            }
            sb.append("<a href=\"");
            sb.append(wrbVar.d.url);
            sb.append("\">");
        }
    }

    public static void b(wrb wrbVar, StringBuilder sb) {
        if (wrbVar != null) {
            if ((wrbVar.a & 128) > 0 && wrbVar.d != null) {
                sb.append("</a>");
            }
            if ((wrbVar.a & 4) > 0) {
                sb.append("</code>");
            }
            if ((wrbVar.a & 8) > 0) {
                sb.append("</s>");
            }
            if ((wrbVar.a & 16) > 0) {
                sb.append("</u>");
            }
            if ((wrbVar.a & 2) > 0) {
                sb.append("</i>");
            }
            if ((wrbVar.a & 1) > 0) {
                sb.append("</b>");
            }
            if ((wrbVar.a & 768) > 0) {
                sb.append("</spoiler>");
            }
        }
    }

    public static String c(Spanned spanned) {
        int i;
        int i2;
        String str;
        int i3;
        int i4;
        String str2;
        int i5;
        StringBuilder sb = new StringBuilder();
        int length = spanned.length();
        int i6 = 0;
        while (i6 < length) {
            int nextSpanTransition = spanned.nextSpanTransition(i6, length, j69.class);
            if (nextSpanTransition < 0) {
                nextSpanTransition = length;
            }
            j69[] j69VarArr = (j69[]) spanned.getSpans(i6, nextSpanTransition, j69.class);
            if (j69VarArr != null) {
                for (j69 j69Var : j69VarArr) {
                    sb.append(j69Var.e ? "<blockquote collapsed>" : "<blockquote>");
                }
            }
            while (i6 < nextSpanTransition) {
                int nextSpanTransition2 = spanned.nextSpanTransition(i6, nextSpanTransition, xrb.class);
                if (nextSpanTransition2 < 0) {
                    nextSpanTransition2 = nextSpanTransition;
                }
                xrb[] xrbVarArr = (xrb[]) spanned.getSpans(i6, nextSpanTransition2, xrb.class);
                String str3 = "<pre>";
                if (xrbVarArr != null) {
                    for (xrb xrbVar : xrbVarArr) {
                        if (xrbVar != null) {
                            a(xrbVar.b, sb);
                        }
                    }
                }
                while (i6 < nextSpanTransition2) {
                    int nextSpanTransition3 = spanned.nextSpanTransition(i6, nextSpanTransition2, ndc.class);
                    if (nextSpanTransition3 < 0) {
                        nextSpanTransition3 = nextSpanTransition2;
                    }
                    ndc[] ndcVarArr = (ndc[]) spanned.getSpans(i6, nextSpanTransition3, ndc.class);
                    String str4 = "\">";
                    if (ndcVarArr != null) {
                        for (ndc ndcVar : ndcVarArr) {
                            a(ndcVar.a, sb);
                            sb.append("<a href=\"");
                            sb.append(ndcVar.getURL());
                            sb.append("\">");
                        }
                    }
                    while (i6 < nextSpanTransition3) {
                        int nextSpanTransition4 = spanned.nextSpanTransition(i6, nextSpanTransition3, kdc.class);
                        if (nextSpanTransition4 < 0) {
                            nextSpanTransition4 = nextSpanTransition3;
                        }
                        kdc[] kdcVarArr = (kdc[]) spanned.getSpans(i6, nextSpanTransition4, kdc.class);
                        if (kdcVarArr != null) {
                            for (kdc kdcVar : kdcVarArr) {
                                if (kdcVar != null) {
                                    sb.append(str3);
                                }
                            }
                        }
                        while (i6 < nextSpanTransition4) {
                            int nextSpanTransition5 = spanned.nextSpanTransition(i6, nextSpanTransition4, ml2.class);
                            int i7 = length;
                            int i8 = nextSpanTransition5 < 0 ? nextSpanTransition4 : nextSpanTransition5;
                            ml2[] ml2VarArr = (ml2[]) spanned.getSpans(i6, i8, ml2.class);
                            int i9 = i6;
                            int i10 = nextSpanTransition;
                            if (ml2VarArr != null) {
                                int i11 = 0;
                                while (i11 < ml2VarArr.length) {
                                    ml2 ml2Var = ml2VarArr[i11];
                                    if (ml2Var != null) {
                                        String str5 = ml2Var.a;
                                        if (TextUtils.isEmpty(str5)) {
                                            sb.append(str3);
                                        } else {
                                            i5 = i11;
                                            zo8.z("<pre lang=\"", str5, str4, sb);
                                            i11 = i5 + 1;
                                        }
                                    }
                                    i5 = i11;
                                    i11 = i5 + 1;
                                }
                            }
                            int i12 = i9;
                            while (i12 < i8) {
                                int nextSpanTransition6 = spanned.nextSpanTransition(i12, i8, gm.class);
                                int i13 = i8;
                                if (nextSpanTransition6 >= 0) {
                                    i8 = nextSpanTransition6;
                                }
                                gm[] gmVarArr = (gm[]) spanned.getSpans(i12, i8, gm.class);
                                int i14 = i12;
                                int i15 = nextSpanTransition2;
                                if (gmVarArr != null) {
                                    int i16 = 0;
                                    while (i16 < gmVarArr.length) {
                                        gm gmVar = gmVarArr[i16];
                                        int i17 = i16;
                                        if (gmVar == null || gmVar.standard) {
                                            str2 = str3;
                                        } else {
                                            str2 = str3;
                                            sb.append("<animated-emoji data-document-id=\"" + gmVar.documentId + str4);
                                        }
                                        i16 = i17 + 1;
                                        str3 = str2;
                                    }
                                }
                                String str6 = str3;
                                int i18 = i14;
                                while (i18 < i8) {
                                    char charAt = spanned.charAt(i18);
                                    if (charAt == '\n') {
                                        sb.append("<br>");
                                    } else if (charAt == '<') {
                                        sb.append("&lt;");
                                    } else if (charAt == '>') {
                                        sb.append("&gt;");
                                    } else if (charAt == '&') {
                                        sb.append("&amp;");
                                    } else {
                                        i = i18;
                                        i2 = nextSpanTransition3;
                                        if (charAt < 55296 || charAt > 57343) {
                                            str = str4;
                                            if (charAt > '~' || charAt < ' ') {
                                                sb.append("&#");
                                                sb.append((int) charAt);
                                                sb.append(";");
                                            } else if (charAt == ' ') {
                                                i3 = i;
                                                while (true) {
                                                    int i19 = i3 + 1;
                                                    if (i19 >= i8 || spanned.charAt(i19) != ' ') {
                                                        break;
                                                    }
                                                    sb.append("&nbsp;");
                                                    i3 = i19;
                                                }
                                                sb.append(' ');
                                                i18 = i3 + 1;
                                                nextSpanTransition3 = i2;
                                                str4 = str;
                                            } else {
                                                sb.append(charAt);
                                            }
                                            i3 = i;
                                            i18 = i3 + 1;
                                            nextSpanTransition3 = i2;
                                            str4 = str;
                                        } else {
                                            if (charAt < 56320 && (i4 = i + 1) < i8) {
                                                str = str4;
                                                char charAt2 = spanned.charAt(i4);
                                                if (charAt2 >= 56320 && charAt2 <= 57343) {
                                                    sb.append("&#");
                                                    sb.append(((charAt - 55296) << 10) | 65536 | (charAt2 - 56320));
                                                    sb.append(";");
                                                    i3 = i4;
                                                    i18 = i3 + 1;
                                                    nextSpanTransition3 = i2;
                                                    str4 = str;
                                                }
                                                i3 = i;
                                                i18 = i3 + 1;
                                                nextSpanTransition3 = i2;
                                                str4 = str;
                                            }
                                            str = str4;
                                            i3 = i;
                                            i18 = i3 + 1;
                                            nextSpanTransition3 = i2;
                                            str4 = str;
                                        }
                                    }
                                    i = i18;
                                    i2 = nextSpanTransition3;
                                    str = str4;
                                    i3 = i;
                                    i18 = i3 + 1;
                                    nextSpanTransition3 = i2;
                                    str4 = str;
                                }
                                int i20 = nextSpanTransition3;
                                String str7 = str4;
                                if (gmVarArr != null) {
                                    for (gm gmVar2 : gmVarArr) {
                                        if (gmVar2 != null && !gmVar2.standard) {
                                            sb.append("</animated-emoji>");
                                        }
                                    }
                                }
                                i12 = i8;
                                i8 = i13;
                                nextSpanTransition2 = i15;
                                str3 = str6;
                                nextSpanTransition3 = i20;
                                str4 = str7;
                            }
                            int i21 = i8;
                            int i22 = nextSpanTransition2;
                            String str8 = str3;
                            int i23 = nextSpanTransition3;
                            String str9 = str4;
                            if (ml2VarArr != null) {
                                for (ml2 ml2Var2 : ml2VarArr) {
                                    if (ml2Var2 != null) {
                                        sb.append("</pre>");
                                    }
                                }
                            }
                            length = i7;
                            nextSpanTransition = i10;
                            i6 = i21;
                            nextSpanTransition2 = i22;
                            str3 = str8;
                            nextSpanTransition3 = i23;
                            str4 = str9;
                        }
                        int i24 = length;
                        int i25 = nextSpanTransition;
                        int i26 = nextSpanTransition2;
                        String str10 = str3;
                        int i27 = nextSpanTransition3;
                        String str11 = str4;
                        if (kdcVarArr != null) {
                            for (kdc kdcVar2 : kdcVarArr) {
                                if (kdcVar2 != null) {
                                    sb.append("</pre>");
                                }
                            }
                        }
                        i6 = nextSpanTransition4;
                        length = i24;
                        nextSpanTransition = i25;
                        nextSpanTransition2 = i26;
                        str3 = str10;
                        nextSpanTransition3 = i27;
                        str4 = str11;
                    }
                    int i28 = length;
                    int i29 = nextSpanTransition;
                    int i30 = nextSpanTransition2;
                    String str12 = str3;
                    int i31 = nextSpanTransition3;
                    if (ndcVarArr != null) {
                        for (ndc ndcVar2 : ndcVarArr) {
                            sb.append("</a>");
                            b(ndcVar2.a, sb);
                        }
                    }
                    length = i28;
                    nextSpanTransition = i29;
                    nextSpanTransition2 = i30;
                    str3 = str12;
                    i6 = i31;
                }
                int i32 = length;
                int i33 = nextSpanTransition;
                int i34 = nextSpanTransition2;
                if (xrbVarArr != null) {
                    for (xrb xrbVar2 : xrbVarArr) {
                        if (xrbVar2 != null) {
                            b(xrbVar2.b, sb);
                        }
                    }
                }
                length = i32;
                nextSpanTransition = i33;
                i6 = i34;
            }
            int i35 = length;
            int i36 = nextSpanTransition;
            if (j69VarArr != null) {
                for (int length2 = j69VarArr.length - 1; length2 >= 0; length2--) {
                    sb.append("</blockquote>");
                }
            }
            length = i35;
            i6 = i36;
        }
        return sb.toString();
    }
}
