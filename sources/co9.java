// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class co9 {
    public static ArrayList d;
    public final int a;
    public final String b;
    public final List c;

    public co9(int i, String str, String... strArr) {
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
            arrayList3.add(new co9(R.drawable.iv_h1, fi6.M0(2131754015, null), "#", "/h1", "/header", "/title", "/heading"));
            d.add(new co9(R.drawable.iv_h2, fi6.M0(2131754014, null), "##", "/h2"));
            d.add(new co9(R.drawable.iv_h3, fi6.M0(2131754013, null), "###", "/h3"));
            d.add(new co9(R.drawable.iv_h4, fi6.M0(2131754012, null), "####", "/h4"));
            d.add(new co9(R.drawable.iv_h5, fi6.M0(2131754011, null), "#####", "/h5"));
            d.add(new co9(R.drawable.iv_h6, fi6.M0(2131754010, null), "######", "/h6"));
            d.add(new co9(R.drawable.iv_quote, fi6.M0(2131753981, null), "|", "/quote"));
            d.add(new co9(R.drawable.iv_pullquote, fi6.M0(2131753982, null), "/pullquote"));
            d.add(new co9(R.drawable.iv_code, fi6.M0(2131754040, null), "```", "/code", "/pre", "/preformatted"));
            d.add(new co9(R.drawable.iv_footer, fi6.M0(2131754017, null), "/footer"));
            d.add(new co9(R.drawable.iv_list, fi6.M0(2131754036, null), "-", "/list"));
            d.add(new co9(R.drawable.iv_ordered_list, fi6.M0(2131754033, null), "1."));
            d.add(new co9(R.drawable.iv_todo, fi6.M0(2131753989, null), "[]", "/todo", "/checklist"));
            d.add(new co9(R.drawable.iv_details, fi6.M0(2131754031, null), ">", "/toggle", "/details"));
            d.add(new co9(R.drawable.iv_button, fi6.M0(2131745650, null), "/button"));
            d.add(new co9(R.drawable.iv_table, fi6.M0(2131754032, null), "/table"));
            d.add(new co9(R.drawable.iv_math, fi6.M0(2131754034, null), "/math", "/latex", "/expression"));
            d.add(new co9(R.drawable.iv_divider, fi6.M0(2131754038, null), "---"));
            d.add(new co9(R.drawable.iv_media, fi6.M0(2131754037, null), "/image", "/pic", "/picture", "/photo", "/img", "/media"));
            d.add(new co9(R.drawable.iv_media, fi6.M0(2131754030, null), "/video", "/vid", "/media"));
            d.add(new co9(R.drawable.iv_audio, fi6.M0(2131754039, null), "/audio", "/music", "/media"));
            d.add(new co9(R.drawable.iv_location, fi6.M0(2131754035, null), "/map", "/location", "/venue"));
            arrayList2 = d;
        }
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            co9 co9Var = (co9) obj;
            if (!lowerCase.isEmpty()) {
                String[] split = co9Var.b.toLowerCase().split(" ");
                int length = split.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        Iterator it = co9Var.c.iterator();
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
            arrayList.add(co9Var);
        }
        return arrayList;
    }
}
