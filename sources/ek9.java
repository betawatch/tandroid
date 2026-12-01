// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class ek9 {
    public static ArrayList d;
    public final int a;
    public final String b;
    public final List c;

    public ek9(int i, String str, String... strArr) {
        this.a = i;
        this.b = str;
        this.c = Arrays.asList(strArr);
    }

    public static ArrayList a(String str) {
        String trim = str == null ? "" : str.trim();
        if (trim.startsWith("/")) {
            trim = trim.substring(1);
        }
        String lowerCase = trim.toLowerCase();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = d;
        if (arrayList2 == null) {
            ArrayList arrayList3 = new ArrayList();
            d = arrayList3;
            arrayList3.add(new ek9(R.drawable.iv_h1, ve6.M0(2131754015, null), "#", "/h1", "/header", "/title", "/heading"));
            d.add(new ek9(R.drawable.iv_h2, ve6.M0(2131754014, null), "##", "/h2"));
            d.add(new ek9(R.drawable.iv_h3, ve6.M0(2131754013, null), "###", "/h3"));
            d.add(new ek9(R.drawable.iv_h4, ve6.M0(2131754012, null), "####", "/h4"));
            d.add(new ek9(R.drawable.iv_h5, ve6.M0(2131754011, null), "#####", "/h5"));
            d.add(new ek9(R.drawable.iv_h6, ve6.M0(2131754010, null), "######", "/h6"));
            d.add(new ek9(R.drawable.iv_quote, ve6.M0(2131753981, null), "|", "/quote"));
            d.add(new ek9(R.drawable.iv_pullquote, ve6.M0(2131753982, null), "/pullquote"));
            d.add(new ek9(R.drawable.iv_code, ve6.M0(2131754040, null), "```", "/code", "/pre", "/preformatted"));
            d.add(new ek9(R.drawable.iv_footer, ve6.M0(2131754017, null), "/footer"));
            d.add(new ek9(R.drawable.iv_list, ve6.M0(2131754036, null), "-", "/list"));
            d.add(new ek9(R.drawable.iv_ordered_list, ve6.M0(2131754033, null), "1."));
            d.add(new ek9(R.drawable.iv_todo, ve6.M0(2131753989, null), "[]", "/todo", "/checklist"));
            d.add(new ek9(R.drawable.iv_details, ve6.M0(2131754031, null), ">", "/toggle", "/details"));
            d.add(new ek9(R.drawable.iv_button, ve6.M0(2131745730, null), "/button"));
            d.add(new ek9(R.drawable.iv_table, ve6.M0(2131754032, null), "/table"));
            d.add(new ek9(R.drawable.iv_math, ve6.M0(2131754034, null), "/math", "/latex", "/expression"));
            d.add(new ek9(R.drawable.iv_divider, ve6.M0(2131754038, null), "---"));
            d.add(new ek9(R.drawable.iv_media, ve6.M0(2131754037, null), "/image", "/pic", "/picture", "/photo", "/img", "/media"));
            d.add(new ek9(R.drawable.iv_media, ve6.M0(2131754030, null), "/video", "/vid", "/media"));
            d.add(new ek9(R.drawable.iv_audio, ve6.M0(2131754039, null), "/audio", "/music", "/media"));
            d.add(new ek9(R.drawable.iv_location, ve6.M0(2131754035, null), "/map", "/location", "/venue"));
            arrayList2 = d;
        }
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ek9 ek9Var = (ek9) obj;
            if (!lowerCase.isEmpty()) {
                String[] split = ek9Var.b.toLowerCase().split(" ");
                int length = split.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        Iterator it = ek9Var.c.iterator();
                        while (it.hasNext()) {
                            String lowerCase2 = ((String) it.next()).toLowerCase();
                            if (lowerCase2.startsWith("/")) {
                                lowerCase2 = lowerCase2.substring(1);
                            }
                            if (lowerCase2.startsWith(lowerCase)) {
                            }
                        }
                    } else {
                        if (split[i2].startsWith(lowerCase)) {
                            break;
                        }
                        i2++;
                    }
                }
            }
            arrayList.add(ek9Var);
        }
        return arrayList;
    }
}
