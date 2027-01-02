// default package

import android.support.v4.media.session.MediaSessionCompat$Token;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class c01 {
    public final boolean a;
    public boolean b;
    public boolean c;
    public int d;
    public final Object e;
    public Object f;
    public final Object g;

    public c01(tgf tgfVar, boolean z) {
        this.g = tgfVar;
        this.e = new ArrayList();
        this.f = "";
        this.d = -1;
        this.a = z;
    }

    public final void a() {
        String str;
        String str2;
        tgf tgfVar = (tgf) this.g;
        if (this.b || this.c) {
            return;
        }
        this.b = true;
        pd9 pd9Var = tgfVar.S1;
        String str3 = (String) this.f;
        pd9Var.getClass();
        xie xieVar = new xie();
        xieVar.gift_ids = new ArrayList<>();
        xieVar.attributes = new ArrayList<>();
        xieVar.offerable = this.a;
        xieVar.offset = str3;
        xieVar.limit = 30;
        ArrayList<Long> arrayList = xieVar.gift_ids;
        ArrayList arrayList2 = pd9Var.b;
        arrayList.addAll(arrayList2);
        boolean n = pd9Var.n();
        pd9Var.k(xieVar.attributes, !n);
        if (!TextUtils.isEmpty(pd9Var.c)) {
            boolean startsWith = pd9Var.c.startsWith("#");
            String str4 = pd9Var.c;
            String replace = startsWith ? str4.substring(1).replace(",", "") : str4.replace(",", "");
            if (replace.matches("\\d{1,9}")) {
                xieVar.gift_num = Integer.parseInt(replace);
            } else {
                String lowerCase = pd9Var.c.toLowerCase();
                int i = 0;
                if (!n && pd9Var.m.isEmpty()) {
                    ArrayList arrayList3 = pd9Var.h;
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList3.get(i2);
                        i2++;
                        swc swcVar = (swc) obj;
                        if (swcVar.document != null && (str2 = swcVar.name) != null && str2.toLowerCase().contains(lowerCase)) {
                            iwc iwcVar = new iwc();
                            iwcVar.document_id = swcVar.document.id;
                            xieVar.attributes.add(iwcVar);
                        }
                    }
                }
                if (pd9Var.n.isEmpty()) {
                    ArrayList arrayList4 = pd9Var.i;
                    int size2 = arrayList4.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        Object obj2 = arrayList4.get(i3);
                        i3++;
                        qwc qwcVar = (qwc) obj2;
                        String str5 = qwcVar.name;
                        if (str5 != null && str5.toLowerCase().contains(lowerCase)) {
                            hwc hwcVar = new hwc();
                            hwcVar.backdrop_id = qwcVar.backdrop_id;
                            xieVar.attributes.add(hwcVar);
                        }
                    }
                }
                if (pd9Var.o.isEmpty()) {
                    ArrayList arrayList5 = pd9Var.j;
                    int size3 = arrayList5.size();
                    int i4 = 0;
                    while (i4 < size3) {
                        Object obj3 = arrayList5.get(i4);
                        i4++;
                        wwc wwcVar = (wwc) obj3;
                        if (wwcVar.document != null && (str = wwcVar.name) != null && str.toLowerCase().contains(lowerCase)) {
                            jwc jwcVar = new jwc();
                            jwcVar.document_id = wwcVar.document.id;
                            xieVar.attributes.add(jwcVar);
                        }
                    }
                }
                if (arrayList2.isEmpty()) {
                    ArrayList arrayList6 = nva.v(pd9Var.a, false).H;
                    int size4 = arrayList6.size();
                    while (i < size4) {
                        Object obj4 = arrayList6.get(i);
                        i++;
                        cwc cwcVar = (cwc) obj4;
                        String str6 = cwcVar.title;
                        if (str6 != null && str6.toLowerCase().contains(lowerCase)) {
                            xieVar.gift_ids.add(Long.valueOf(cwcVar.id));
                        }
                    }
                }
            }
        }
        this.d = ConnectionsManager.getInstance(tgfVar.a).sendRequest(xieVar, new xfa(this, (byte) 18));
    }

    public c01(ure ureVar, int i, c01 c01Var, ff3 ff3Var, boolean z) {
        this.b = true;
        this.c = false;
        this.e = ureVar;
        this.d = i;
        this.a = z;
        this.f = c01Var;
        this.g = ff3Var;
    }

    public c01(boolean z, int i, String str, String str2, MediaSessionCompat$Token mediaSessionCompat$Token, boolean z2, boolean z3) {
        this.a = z;
        this.d = i;
        this.f = str;
        this.g = str2;
        this.e = mediaSessionCompat$Token;
        this.b = z2;
        this.c = z3;
    }
}
