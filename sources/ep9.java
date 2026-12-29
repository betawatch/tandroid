// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class ep9 {
    public static ArrayList d;
    public final int a;
    public final String b;
    public final List c;

    public ep9(int i, String str, String... strArr) {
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
            arrayList3.add(new ep9(R.drawable.iv_h1, fj6.M0(2131753983, null), "#", "/h1", "/header", "/title", "/heading"));
            d.add(new ep9(R.drawable.iv_h2, fj6.M0(2131753982, null), "##", "/h2"));
            d.add(new ep9(R.drawable.iv_h3, fj6.M0(2131753981, null), "###", "/h3"));
            d.add(new ep9(R.drawable.iv_h4, fj6.M0(2131753980, null), "####", "/h4"));
            d.add(new ep9(R.drawable.iv_h5, fj6.M0(2131753979, null), "#####", "/h5"));
            d.add(new ep9(R.drawable.iv_h6, fj6.M0(2131753978, null), "######", "/h6"));
            d.add(new ep9(R.drawable.iv_quote, fj6.M0(2131753949, null), "|", "/quote"));
            d.add(new ep9(R.drawable.iv_pullquote, fj6.M0(2131753950, null), "/pullquote"));
            d.add(new ep9(R.drawable.iv_code, fj6.M0(2131754008, null), "```", "/code", "/pre", "/preformatted"));
            d.add(new ep9(R.drawable.iv_footer, fj6.M0(2131753985, null), "/footer"));
            d.add(new ep9(R.drawable.iv_list, fj6.M0(2131754004, null), "-", "/list"));
            d.add(new ep9(R.drawable.iv_ordered_list, fj6.M0(2131754001, null), "1."));
            d.add(new ep9(R.drawable.iv_todo, fj6.M0(2131753957, null), "[]", "/todo", "/checklist"));
            d.add(new ep9(R.drawable.iv_details, fj6.M0(2131753999, null), ">", "/toggle", "/details"));
            d.add(new ep9(R.drawable.iv_button, fj6.M0(2131745539, null), "/button"));
            d.add(new ep9(R.drawable.iv_table, fj6.M0(2131754000, null), "/table"));
            d.add(new ep9(R.drawable.iv_math, fj6.M0(2131754002, null), "/math", "/latex", "/expression"));
            d.add(new ep9(R.drawable.iv_divider, fj6.M0(2131754006, null), "---"));
            d.add(new ep9(R.drawable.iv_media, fj6.M0(2131754005, null), "/image", "/pic", "/picture", "/photo", "/img", "/media"));
            d.add(new ep9(R.drawable.iv_media, fj6.M0(2131753998, null), "/video", "/vid", "/media"));
            d.add(new ep9(R.drawable.iv_audio, fj6.M0(2131754007, null), "/audio", "/music", "/media"));
            d.add(new ep9(R.drawable.iv_location, fj6.M0(2131754003, null), "/map", "/location", "/venue"));
            arrayList2 = d;
        }
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ep9 ep9Var = (ep9) obj;
            if (!lowerCase.isEmpty()) {
                String[] split = ep9Var.b.toLowerCase().split(" ");
                int length = split.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        Iterator it = ep9Var.c.iterator();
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
            arrayList.add(ep9Var);
        }
        return arrayList;
    }
}
