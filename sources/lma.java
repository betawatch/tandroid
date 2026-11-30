// default package

import android.location.Address;
import android.location.Geocoder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lma implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;
    public final /* synthetic */ double c;
    public final /* synthetic */ double d;

    public /* synthetic */ lma(FrameLayout frameLayout, double d, double d2, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = d;
        this.d = d2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                mma mmaVar = (mma) this.b;
                double d = this.c;
                double d2 = this.d;
                try {
                    List<Address> fromLocation = new Geocoder(a.b, sc6.D0().y).getFromLocation(d, d2, 1);
                    if (fromLocation.isEmpty()) {
                        String c = me6.c(d2, d);
                        mmaVar.L = c;
                        if (c == null) {
                            mmaVar.L = "";
                        } else {
                            mmaVar.L = "🌊 " + ((Object) mmaVar.L);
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
                        mmaVar.L = sb.toString();
                        String b = me6.b(address.getCountryCode());
                        if (b != null && yv3.g(b) != null) {
                            mmaVar.L = b + " " + ((Object) mmaVar.L);
                        }
                    }
                } catch (Exception unused) {
                }
                gl.d3(new lma(mmaVar, d, d2, (byte) 1));
                break;
            case 1:
                mma mmaVar2 = (mma) this.b;
                double d3 = this.c;
                double d4 = this.d;
                mmaVar2.I = d3;
                mmaVar2.J = d4;
                mmaVar2.H = false;
                CharSequence charSequence = mmaVar2.L;
                qoa qoaVar = mmaVar2.d;
                CharSequence m = yv3.m(charSequence, qoaVar.getPaint().getFontMetricsInt(), false, null, 0);
                mmaVar2.L = m;
                qoaVar.l(m, false);
                break;
            default:
                ((x42) this.b).f0(this.c, this.d);
                break;
        }
    }
}
