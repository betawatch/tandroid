// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class q8f {
    public final boolean a;
    public boolean d;
    public boolean e;
    public final /* synthetic */ r8f g;
    public final ArrayList b = new ArrayList();
    public String c = "";
    public int f = -1;

    public q8f(r8f r8fVar, boolean z) {
        this.g = r8fVar;
        this.a = z;
    }

    public final void a() {
        String str;
        String str2;
        if (this.d || this.e) {
            return;
        }
        this.d = true;
        r8f r8fVar = this.g;
        xm9 xm9Var = r8fVar.S1;
        String str3 = this.c;
        xm9Var.getClass();
        o9e o9eVar = new o9e();
        o9eVar.gift_ids = new ArrayList<>();
        o9eVar.attributes = new ArrayList<>();
        o9eVar.offerable = this.a;
        o9eVar.offset = str3;
        o9eVar.limit = 30;
        ArrayList<Long> arrayList = o9eVar.gift_ids;
        ArrayList arrayList2 = xm9Var.b;
        arrayList.addAll(arrayList2);
        boolean n = xm9Var.n();
        xm9Var.k(o9eVar.attributes, !n);
        if (!TextUtils.isEmpty(xm9Var.c)) {
            boolean startsWith = xm9Var.c.startsWith("#");
            String str4 = xm9Var.c;
            String replace = startsWith ? str4.substring(1).replace(",", "") : str4.replace(",", "");
            if (replace.matches("\\d{1,9}")) {
                o9eVar.gift_num = Integer.parseInt(replace);
            } else {
                String lowerCase = xm9Var.c.toLowerCase();
                int i = 0;
                if (!n && xm9Var.m.isEmpty()) {
                    ArrayList arrayList3 = xm9Var.h;
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList3.get(i2);
                        i2++;
                        lsc lscVar = (lsc) obj;
                        if (lscVar.document != null && (str2 = lscVar.name) != null && str2.toLowerCase().contains(lowerCase)) {
                            bsc bscVar = new bsc();
                            bscVar.document_id = lscVar.document.id;
                            o9eVar.attributes.add(bscVar);
                        }
                    }
                }
                if (xm9Var.n.isEmpty()) {
                    ArrayList arrayList4 = xm9Var.i;
                    int size2 = arrayList4.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        Object obj2 = arrayList4.get(i3);
                        i3++;
                        jsc jscVar = (jsc) obj2;
                        String str5 = jscVar.name;
                        if (str5 != null && str5.toLowerCase().contains(lowerCase)) {
                            asc ascVar = new asc();
                            ascVar.backdrop_id = jscVar.backdrop_id;
                            o9eVar.attributes.add(ascVar);
                        }
                    }
                }
                if (xm9Var.o.isEmpty()) {
                    ArrayList arrayList5 = xm9Var.j;
                    int size3 = arrayList5.size();
                    int i4 = 0;
                    while (i4 < size3) {
                        Object obj3 = arrayList5.get(i4);
                        i4++;
                        psc pscVar = (psc) obj3;
                        if (pscVar.document != null && (str = pscVar.name) != null && str.toLowerCase().contains(lowerCase)) {
                            csc cscVar = new csc();
                            cscVar.document_id = pscVar.document.id;
                            o9eVar.attributes.add(cscVar);
                        }
                    }
                }
                if (arrayList2.isEmpty()) {
                    ArrayList arrayList6 = h7b.v(xm9Var.a, false).H;
                    int size4 = arrayList6.size();
                    while (i < size4) {
                        Object obj4 = arrayList6.get(i);
                        i++;
                        TL_stars.StarGift starGift = (TL_stars.StarGift) obj4;
                        String str6 = starGift.title;
                        if (str6 != null && str6.toLowerCase().contains(lowerCase)) {
                            o9eVar.gift_ids.add(Long.valueOf(starGift.id));
                        }
                    }
                }
            }
        }
        this.f = ConnectionsManager.getInstance(r8fVar.a).sendRequest(o9eVar, new dra(this, (byte) 18));
    }
}
