// default package

import android.location.Address;
import android.location.Geocoder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ira implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;
    public final /* synthetic */ double c;
    public final /* synthetic */ double d;

    public /* synthetic */ ira(FrameLayout frameLayout, double d, double d2, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = d;
        this.d = d2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                kra kraVar = (kra) this.b;
                double d = this.c;
                double d2 = this.d;
                try {
                    List<Address> fromLocation = new Geocoder(a.b, fg6.D0().y).getFromLocation(d, d2, 1);
                    if (fromLocation.isEmpty()) {
                        String c = zh6.c(d2, d);
                        kraVar.L = c;
                        if (c == null) {
                            kraVar.L = "";
                        } else {
                            kraVar.L = "🌊 " + ((Object) kraVar.L);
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
                        kraVar.L = sb.toString();
                        String b = zh6.b(address.getCountryCode());
                        if (b != null && yx3.g(b) != null) {
                            kraVar.L = b + " " + ((Object) kraVar.L);
                        }
                    }
                } catch (Exception unused) {
                }
                ul.e3(new ira(kraVar, d, d2, (byte) 1));
                break;
            case 1:
                kra kraVar2 = (kra) this.b;
                double d3 = this.c;
                double d4 = this.d;
                kraVar2.I = d3;
                kraVar2.J = d4;
                kraVar2.H = false;
                CharSequence charSequence = kraVar2.L;
                tta ttaVar = kraVar2.d;
                CharSequence m = yx3.m(charSequence, ttaVar.getPaint().getFontMetricsInt(), false, null, 0);
                kraVar2.L = m;
                ttaVar.l(m, false);
                break;
            default:
                ((h62) this.b).v0(this.c, this.d);
                break;
        }
    }
}
