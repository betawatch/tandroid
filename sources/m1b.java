// default package

import android.location.Address;
import android.location.Geocoder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m1b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;
    public final /* synthetic */ double c;
    public final /* synthetic */ double d;

    public /* synthetic */ m1b(FrameLayout frameLayout, double d, double d2, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = d;
        this.d = d2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                n1b n1bVar = (n1b) this.b;
                double d = this.c;
                double d2 = this.d;
                try {
                    List<Address> fromLocation = new Geocoder(a.b, oo6.D0().y).getFromLocation(d, d2, 1);
                    if (fromLocation.isEmpty()) {
                        String c = jq6.c(d2, d);
                        n1bVar.O = c;
                        if (c == null) {
                            n1bVar.O = "";
                        } else {
                            n1bVar.O = "🌊 " + ((Object) n1bVar.O);
                        }
                    } else {
                        Address address = fromLocation.get(0);
                        StringBuilder sb = new StringBuilder();
                        HashSet hashSet = new HashSet();
                        hashSet.add(address.getSubAdminArea());
                        hashSet.add(address.getAdminArea());
                        hashSet.add(address.getLocality());
                        hashSet.add(address.getCountryName());
                        Iterator it = hashSet.iterator();
                        while (it.hasNext()) {
                            String str = (String) it.next();
                            if (!TextUtils.isEmpty(str)) {
                                if (sb.length() > 0) {
                                    sb.append(", ");
                                }
                                sb.append(str);
                            }
                        }
                        n1bVar.O = sb.toString();
                        String b = jq6.b(address.getCountryCode());
                        if (b != null && o24.g(b) != null) {
                            n1bVar.O = b + " " + ((Object) n1bVar.O);
                        }
                    }
                } catch (Exception unused) {
                }
                an.h3(new m1b(n1bVar, d, d2, (byte) 1));
                break;
            case 1:
                n1b n1bVar2 = (n1b) this.b;
                double d3 = this.c;
                double d4 = this.d;
                n1bVar2.L = d3;
                n1bVar2.M = d4;
                n1bVar2.K = false;
                CharSequence charSequence = n1bVar2.O;
                j4b j4bVar = n1bVar2.d;
                CharSequence m = o24.m(charSequence, j4bVar.getPaint().getFontMetricsInt(), false, null, 0);
                n1bVar2.O = m;
                j4bVar.l(m, false);
                break;
            default:
                ((z72) this.b).w0(this.c, this.d);
                break;
        }
    }
}
