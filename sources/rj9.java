// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class rj9 {
    public static ArrayList d;
    public final int a;
    public final String b;
    public final List c;

    public rj9(int i, String str, String... strArr) {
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
            arrayList3.add(new rj9(R.drawable.iv_h1, rf6.M0(2131753983, null), "#", "/h1", "/header", "/title", "/heading"));
            d.add(new rj9(R.drawable.iv_h2, rf6.M0(2131753982, null), "##", "/h2"));
            d.add(new rj9(R.drawable.iv_h3, rf6.M0(2131753981, null), "###", "/h3"));
            d.add(new rj9(R.drawable.iv_h4, rf6.M0(2131753980, null), "####", "/h4"));
            d.add(new rj9(R.drawable.iv_h5, rf6.M0(2131753979, null), "#####", "/h5"));
            d.add(new rj9(R.drawable.iv_h6, rf6.M0(2131753978, null), "######", "/h6"));
            d.add(new rj9(R.drawable.iv_quote, rf6.M0(2131753949, null), "|", "/quote"));
            d.add(new rj9(R.drawable.iv_pullquote, rf6.M0(2131753950, null), "/pullquote"));
            d.add(new rj9(R.drawable.iv_code, rf6.M0(2131754008, null), "```", "/code", "/pre", "/preformatted"));
            d.add(new rj9(R.drawable.iv_footer, rf6.M0(2131753985, null), "/footer"));
            d.add(new rj9(R.drawable.iv_list, rf6.M0(2131754004, null), "-", "/list"));
            d.add(new rj9(R.drawable.iv_ordered_list, rf6.M0(2131754001, null), "1."));
            d.add(new rj9(R.drawable.iv_todo, rf6.M0(2131753957, null), "[]", "/todo", "/checklist"));
            d.add(new rj9(R.drawable.iv_details, rf6.M0(2131753999, null), ">", "/toggle", "/details"));
            d.add(new rj9(R.drawable.iv_button, rf6.M0(2131745539, null), "/button"));
            d.add(new rj9(R.drawable.iv_table, rf6.M0(2131754000, null), "/table"));
            d.add(new rj9(R.drawable.iv_math, rf6.M0(2131754002, null), "/math", "/latex", "/expression"));
            d.add(new rj9(R.drawable.iv_divider, rf6.M0(2131754006, null), "---"));
            d.add(new rj9(R.drawable.iv_media, rf6.M0(2131754005, null), "/image", "/pic", "/picture", "/photo", "/img", "/media"));
            d.add(new rj9(R.drawable.iv_media, rf6.M0(2131753998, null), "/video", "/vid", "/media"));
            d.add(new rj9(R.drawable.iv_audio, rf6.M0(2131754007, null), "/audio", "/music", "/media"));
            d.add(new rj9(R.drawable.iv_location, rf6.M0(2131754003, null), "/map", "/location", "/venue"));
            arrayList2 = d;
        }
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            rj9 rj9Var = (rj9) obj;
            if (!lowerCase.isEmpty()) {
                String[] split = rj9Var.b.toLowerCase().split(" ");
                int length = split.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        Iterator it = rj9Var.c.iterator();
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
            arrayList.add(rj9Var);
        }
        return arrayList;
    }
}
