// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class ci9 {
    public static ArrayList d;
    public final int a;
    public final String b;
    public final List c;

    public ci9(int i, String str, String... strArr) {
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
            arrayList3.add(new ci9(R.drawable.iv_h1, nd6.M0(2131753991, null), "#", "/h1", "/header", "/title", "/heading"));
            d.add(new ci9(R.drawable.iv_h2, nd6.M0(2131753990, null), "##", "/h2"));
            d.add(new ci9(R.drawable.iv_h3, nd6.M0(2131753989, null), "###", "/h3"));
            d.add(new ci9(R.drawable.iv_h4, nd6.M0(2131753988, null), "####", "/h4"));
            d.add(new ci9(R.drawable.iv_h5, nd6.M0(2131753987, null), "#####", "/h5"));
            d.add(new ci9(R.drawable.iv_h6, nd6.M0(2131753986, null), "######", "/h6"));
            d.add(new ci9(R.drawable.iv_quote, nd6.M0(2131753957, null), "|", "/quote"));
            d.add(new ci9(R.drawable.iv_pullquote, nd6.M0(2131753958, null), "/pullquote"));
            d.add(new ci9(R.drawable.iv_code, nd6.M0(2131754016, null), "```", "/code", "/pre", "/preformatted"));
            d.add(new ci9(R.drawable.iv_footer, nd6.M0(2131753993, null), "/footer"));
            d.add(new ci9(R.drawable.iv_list, nd6.M0(2131754012, null), "-", "/list"));
            d.add(new ci9(R.drawable.iv_ordered_list, nd6.M0(2131754009, null), "1."));
            d.add(new ci9(R.drawable.iv_todo, nd6.M0(2131753965, null), "[]", "/todo", "/checklist"));
            d.add(new ci9(R.drawable.iv_details, nd6.M0(2131754007, null), ">", "/toggle", "/details"));
            d.add(new ci9(R.drawable.iv_button, nd6.M0(2131745706, null), "/button"));
            d.add(new ci9(R.drawable.iv_table, nd6.M0(2131754008, null), "/table"));
            d.add(new ci9(R.drawable.iv_math, nd6.M0(2131754010, null), "/math", "/latex", "/expression"));
            d.add(new ci9(R.drawable.iv_divider, nd6.M0(2131754014, null), "---"));
            d.add(new ci9(R.drawable.iv_media, nd6.M0(2131754013, null), "/image", "/pic", "/picture", "/photo", "/img", "/media"));
            d.add(new ci9(R.drawable.iv_media, nd6.M0(2131754006, null), "/video", "/vid", "/media"));
            d.add(new ci9(R.drawable.iv_audio, nd6.M0(2131754015, null), "/audio", "/music", "/media"));
            d.add(new ci9(R.drawable.iv_location, nd6.M0(2131754011, null), "/map", "/location", "/venue"));
            arrayList2 = d;
        }
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ci9 ci9Var = (ci9) obj;
            if (!lowerCase.isEmpty()) {
                String[] split = ci9Var.b.toLowerCase().split(" ");
                int length = split.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        Iterator it = ci9Var.c.iterator();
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
            arrayList.add(ci9Var);
        }
        return arrayList;
    }
}
