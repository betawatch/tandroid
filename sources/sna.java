// default package

import android.location.Address;
import android.location.Geocoder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sna implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;
    public final /* synthetic */ double c;
    public final /* synthetic */ double d;

    public /* synthetic */ sna(FrameLayout frameLayout, double d, double d2, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = d;
        this.d = d2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                tna tnaVar = (tna) this.b;
                double d = this.c;
                double d2 = this.d;
                try {
                    List<Address> fromLocation = new Geocoder(a.b, xd6.D0().y).getFromLocation(d, d2, 1);
                    if (fromLocation.isEmpty()) {
                        String c = rf6.c(d2, d);
                        tnaVar.L = c;
                        if (c == null) {
                            tnaVar.L = "";
                        } else {
                            tnaVar.L = "🌊 " + ((Object) tnaVar.L);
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
                        tnaVar.L = sb.toString();
                        String b = rf6.b(address.getCountryCode());
                        if (b != null && bw3.g(b) != null) {
                            tnaVar.L = b + " " + ((Object) tnaVar.L);
                        }
                    }
                } catch (Exception unused) {
                }
                hl.d3(new sna(tnaVar, d, d2, (byte) 1));
                break;
            case 1:
                tna tnaVar2 = (tna) this.b;
                double d3 = this.c;
                double d4 = this.d;
                tnaVar2.I = d3;
                tnaVar2.J = d4;
                tnaVar2.H = false;
                CharSequence charSequence = tnaVar2.L;
                xpa xpaVar = tnaVar2.d;
                CharSequence m = bw3.m(charSequence, xpaVar.getPaint().getFontMetricsInt(), false, null, 0);
                tnaVar2.L = m;
                xpaVar.l(m, false);
                break;
            default:
                ((x42) this.b).g0(this.c, this.d);
                break;
        }
    }
}
