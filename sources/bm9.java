// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class bm9 {
    public static ArrayList d;
    public final int a;
    public final String b;
    public final List c;

    public bm9(int i, String str, String... strArr) {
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
            arrayList3.add(new bm9(R.drawable.iv_h1, ag6.M0(2131754015, null), "#", "/h1", "/header", "/title", "/heading"));
            d.add(new bm9(R.drawable.iv_h2, ag6.M0(2131754014, null), "##", "/h2"));
            d.add(new bm9(R.drawable.iv_h3, ag6.M0(2131754013, null), "###", "/h3"));
            d.add(new bm9(R.drawable.iv_h4, ag6.M0(2131754012, null), "####", "/h4"));
            d.add(new bm9(R.drawable.iv_h5, ag6.M0(2131754011, null), "#####", "/h5"));
            d.add(new bm9(R.drawable.iv_h6, ag6.M0(2131754010, null), "######", "/h6"));
            d.add(new bm9(R.drawable.iv_quote, ag6.M0(2131753981, null), "|", "/quote"));
            d.add(new bm9(R.drawable.iv_pullquote, ag6.M0(2131753982, null), "/pullquote"));
            d.add(new bm9(R.drawable.iv_code, ag6.M0(2131754040, null), "```", "/code", "/pre", "/preformatted"));
            d.add(new bm9(R.drawable.iv_footer, ag6.M0(2131754017, null), "/footer"));
            d.add(new bm9(R.drawable.iv_list, ag6.M0(2131754036, null), "-", "/list"));
            d.add(new bm9(R.drawable.iv_ordered_list, ag6.M0(2131754033, null), "1."));
            d.add(new bm9(R.drawable.iv_todo, ag6.M0(2131753989, null), "[]", "/todo", "/checklist"));
            d.add(new bm9(R.drawable.iv_details, ag6.M0(2131754031, null), ">", "/toggle", "/details"));
            d.add(new bm9(R.drawable.iv_button, ag6.M0(2131745682, null), "/button"));
            d.add(new bm9(R.drawable.iv_table, ag6.M0(2131754032, null), "/table"));
            d.add(new bm9(R.drawable.iv_math, ag6.M0(2131754034, null), "/math", "/latex", "/expression"));
            d.add(new bm9(R.drawable.iv_divider, ag6.M0(2131754038, null), "---"));
            d.add(new bm9(R.drawable.iv_media, ag6.M0(2131754037, null), "/image", "/pic", "/picture", "/photo", "/img", "/media"));
            d.add(new bm9(R.drawable.iv_media, ag6.M0(2131754030, null), "/video", "/vid", "/media"));
            d.add(new bm9(R.drawable.iv_audio, ag6.M0(2131754039, null), "/audio", "/music", "/media"));
            d.add(new bm9(R.drawable.iv_location, ag6.M0(2131754035, null), "/map", "/location", "/venue"));
            arrayList2 = d;
        }
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            bm9 bm9Var = (bm9) obj;
            if (!lowerCase.isEmpty()) {
                String[] split = bm9Var.b.toLowerCase().split(" ");
                int length = split.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        Iterator it = bm9Var.c.iterator();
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
            arrayList.add(bm9Var);
        }
        return arrayList;
    }
}
