// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class dq9 {
    public static ArrayList d;
    public final int a;
    public final String b;
    public final List c;

    public dq9(int i, String str, String... strArr) {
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
            arrayList3.add(new dq9(R.drawable.iv_h1, wi6.M0(2131754015, null), "#", "/h1", "/header", "/title", "/heading"));
            d.add(new dq9(R.drawable.iv_h2, wi6.M0(2131754014, null), "##", "/h2"));
            d.add(new dq9(R.drawable.iv_h3, wi6.M0(2131754013, null), "###", "/h3"));
            d.add(new dq9(R.drawable.iv_h4, wi6.M0(2131754012, null), "####", "/h4"));
            d.add(new dq9(R.drawable.iv_h5, wi6.M0(2131754011, null), "#####", "/h5"));
            d.add(new dq9(R.drawable.iv_h6, wi6.M0(2131754010, null), "######", "/h6"));
            d.add(new dq9(R.drawable.iv_quote, wi6.M0(2131753981, null), "|", "/quote"));
            d.add(new dq9(R.drawable.iv_pullquote, wi6.M0(2131753982, null), "/pullquote"));
            d.add(new dq9(R.drawable.iv_code, wi6.M0(2131754040, null), "```", "/code", "/pre", "/preformatted"));
            d.add(new dq9(R.drawable.iv_footer, wi6.M0(2131754017, null), "/footer"));
            d.add(new dq9(R.drawable.iv_list, wi6.M0(2131754036, null), "-", "/list"));
            d.add(new dq9(R.drawable.iv_ordered_list, wi6.M0(2131754033, null), "1."));
            d.add(new dq9(R.drawable.iv_todo, wi6.M0(2131753989, null), "[]", "/todo", "/checklist"));
            d.add(new dq9(R.drawable.iv_details, wi6.M0(2131754031, null), ">", "/toggle", "/details"));
            d.add(new dq9(R.drawable.iv_button, wi6.M0(2131745600, null), "/button"));
            d.add(new dq9(R.drawable.iv_table, wi6.M0(2131754032, null), "/table"));
            d.add(new dq9(R.drawable.iv_math, wi6.M0(2131754034, null), "/math", "/latex", "/expression"));
            d.add(new dq9(R.drawable.iv_divider, wi6.M0(2131754038, null), "---"));
            d.add(new dq9(R.drawable.iv_media, wi6.M0(2131754037, null), "/image", "/pic", "/picture", "/photo", "/img", "/media"));
            d.add(new dq9(R.drawable.iv_media, wi6.M0(2131754030, null), "/video", "/vid", "/media"));
            d.add(new dq9(R.drawable.iv_audio, wi6.M0(2131754039, null), "/audio", "/music", "/media"));
            d.add(new dq9(R.drawable.iv_location, wi6.M0(2131754035, null), "/map", "/location", "/venue"));
            arrayList2 = d;
        }
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            dq9 dq9Var = (dq9) obj;
            if (!lowerCase.isEmpty()) {
                String[] split = dq9Var.b.toLowerCase().split(" ");
                int length = split.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        Iterator it = dq9Var.c.iterator();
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
            arrayList.add(dq9Var);
        }
        return arrayList;
    }
}
