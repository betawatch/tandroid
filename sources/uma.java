// default package

import android.location.Address;
import android.location.Geocoder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uma implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;
    public final /* synthetic */ double c;
    public final /* synthetic */ double d;

    public /* synthetic */ uma(FrameLayout frameLayout, double d, double d2, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = d;
        this.d = d2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                vma vmaVar = (vma) this.b;
                double d = this.c;
                double d2 = this.d;
                try {
                    List<Address> fromLocation = new Geocoder(a.b, nd6.D0().y).getFromLocation(d, d2, 1);
                    if (fromLocation.isEmpty()) {
                        String c = hf6.c(d2, d);
                        vmaVar.L = c;
                        if (c == null) {
                            vmaVar.L = "";
                        } else {
                            vmaVar.L = "🌊 " + ((Object) vmaVar.L);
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
                        vmaVar.L = sb.toString();
                        String b = hf6.b(address.getCountryCode());
                        if (b != null && uw3.g(b) != null) {
                            vmaVar.L = b + " " + ((Object) vmaVar.L);
                        }
                    }
                } catch (Exception unused) {
                }
                hm.c3(new uma(vmaVar, d, d2, (byte) 1));
                break;
            case 1:
                vma vmaVar2 = (vma) this.b;
                double d3 = this.c;
                double d4 = this.d;
                vmaVar2.I = d3;
                vmaVar2.J = d4;
                vmaVar2.H = false;
                CharSequence charSequence = vmaVar2.L;
                yoa yoaVar = vmaVar2.d;
                CharSequence m = uw3.m(charSequence, yoaVar.getPaint().getFontMetricsInt(), false, null, 0);
                vmaVar2.L = m;
                yoaVar.l(m, false);
                break;
            default:
                ((t52) this.b).g0(this.c, this.d);
                break;
        }
    }
}
