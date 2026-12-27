// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class hee {
    public final boolean a;
    public boolean d;
    public boolean e;
    public final /* synthetic */ iee g;
    public final ArrayList b = new ArrayList();
    public String c = "";
    public int f = -1;

    public hee(iee ieeVar, boolean z) {
        this.g = ieeVar;
        this.a = z;
    }

    public final void a() {
        String str;
        String str2;
        if (this.d || this.e) {
            return;
        }
        this.d = true;
        iee ieeVar = this.g;
        ju9 ju9Var = ieeVar.S1;
        String str3 = this.c;
        ju9Var.getClass();
        ted tedVar = new ted();
        tedVar.gift_ids = new ArrayList<>();
        tedVar.attributes = new ArrayList<>();
        tedVar.offerable = this.a;
        tedVar.offset = str3;
        tedVar.limit = 30;
        ArrayList<Long> arrayList = tedVar.gift_ids;
        ArrayList arrayList2 = ju9Var.b;
        arrayList.addAll(arrayList2);
        boolean m = ju9Var.m();
        ju9Var.l(tedVar.attributes, !m);
        if (!TextUtils.isEmpty(ju9Var.c)) {
            boolean startsWith = ju9Var.c.startsWith("#");
            String str4 = ju9Var.c;
            String replace = startsWith ? str4.substring(1).replace(",", "") : str4.replace(",", "");
            if (replace.matches("\\d{1,9}")) {
                tedVar.gift_num = Integer.parseInt(replace);
            } else {
                String lowerCase = ju9Var.c.toLowerCase();
                int i = 0;
                if (!m && ju9Var.l.isEmpty()) {
                    ArrayList arrayList3 = ju9Var.h;
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList3.get(i2);
                        i2++;
                        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj;
                        if (stargiftattributemodel.document != null && (str2 = stargiftattributemodel.name) != null && str2.toLowerCase().contains(lowerCase)) {
                            TL_stars.starGiftAttributeIdModel stargiftattributeidmodel = new TL_stars.starGiftAttributeIdModel();
                            stargiftattributeidmodel.document_id = stargiftattributemodel.document.id;
                            tedVar.attributes.add(stargiftattributeidmodel);
                        }
                    }
                }
                if (ju9Var.m.isEmpty()) {
                    ArrayList arrayList4 = ju9Var.i;
                    int size2 = arrayList4.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        Object obj2 = arrayList4.get(i3);
                        i3++;
                        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj2;
                        String str5 = stargiftattributebackdrop.name;
                        if (str5 != null && str5.toLowerCase().contains(lowerCase)) {
                            TL_stars.starGiftAttributeIdBackdrop stargiftattributeidbackdrop = new TL_stars.starGiftAttributeIdBackdrop();
                            stargiftattributeidbackdrop.backdrop_id = stargiftattributebackdrop.backdrop_id;
                            tedVar.attributes.add(stargiftattributeidbackdrop);
                        }
                    }
                }
                if (ju9Var.n.isEmpty()) {
                    ArrayList arrayList5 = ju9Var.j;
                    int size3 = arrayList5.size();
                    int i4 = 0;
                    while (i4 < size3) {
                        Object obj3 = arrayList5.get(i4);
                        i4++;
                        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj3;
                        if (stargiftattributepattern.document != null && (str = stargiftattributepattern.name) != null && str.toLowerCase().contains(lowerCase)) {
                            TL_stars.starGiftAttributeIdPattern stargiftattributeidpattern = new TL_stars.starGiftAttributeIdPattern();
                            stargiftattributeidpattern.document_id = stargiftattributepattern.document.id;
                            tedVar.attributes.add(stargiftattributeidpattern);
                        }
                    }
                }
                if (arrayList2.isEmpty()) {
                    ArrayList arrayList6 = sgb.v(ju9Var.a, false).H;
                    int size4 = arrayList6.size();
                    while (i < size4) {
                        Object obj4 = arrayList6.get(i);
                        i++;
                        TL_stars.StarGift starGift = (TL_stars.StarGift) obj4;
                        String str6 = starGift.title;
                        if (str6 != null && str6.toLowerCase().contains(lowerCase)) {
                            tedVar.gift_ids.add(Long.valueOf(starGift.id));
                        }
                    }
                }
            }
        }
        this.f = ConnectionsManager.getInstance(ieeVar.a).sendRequest(tedVar, new sja(this, (byte) 19));
    }
}
