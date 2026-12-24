// default package

import android.text.TextUtils;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class obb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ meb b;
    public final /* synthetic */ String c;

    public /* synthetic */ obb(meb mebVar, String str, byte b) {
        this.a = b;
        this.b = mebVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                meb mebVar = this.b;
                String str = this.c;
                m31.w(mebVar.getContext(), pq7.v1(mebVar.a).r4.V1.f + str, false);
                break;
            case 1:
                meb mebVar2 = this.b;
                String str2 = this.c;
                m31.w(mebVar2.getContext(), pq7.v1(mebVar2.a).r4.V1.f + str2, false);
                break;
            case 2:
                meb mebVar3 = this.b;
                String str3 = this.c;
                m31.w(mebVar3.getContext(), pq7.v1(mebVar3.a).r4.V1.f + str3, false);
                break;
            case 3:
                meb mebVar4 = this.b;
                String str4 = this.c;
                m31.w(mebVar4.getContext(), pq7.v1(mebVar4.a).r4.V1.f + str4, false);
                break;
            case 4:
                meb mebVar5 = this.b;
                String str5 = this.c;
                long j = mebVar5.R1;
                mebVar5.e2.setLoading(false);
                if (!TextUtils.isEmpty(str5)) {
                    mebVar5.dismiss();
                    e R = LaunchActivity.R();
                    if (R != null) {
                        if (R instanceof yx1) {
                            yx1 yx1Var = (yx1) R;
                            if (yx1Var.a() == j) {
                                d61.b0(yx1Var).I(R.raw.gift, xo6.M0(2131744546, null), cn.W2(xo6.a0(null, null, 2131744544, km3.s(j)))).k(true);
                                break;
                            }
                        }
                        j38 f = j38.f(mebVar5.a);
                        Long valueOf = Long.valueOf(j);
                        Boolean bool = Boolean.FALSE;
                        f.k(6, valueOf, bool);
                        j38.f(mebVar5.a).k(5, Long.valueOf(j), bool);
                        yx1 na = yx1.na(j);
                        na.whenFullyVisible(new abb(mebVar5, na, (byte) 8));
                        R.presentFragment(na);
                        break;
                    }
                } else {
                    mebVar5.D2(0, true, null);
                    break;
                }
                break;
            case 5:
                meb mebVar6 = this.b;
                cn.g(this.c);
                w51 k = mebVar6.j().k(false);
                k.u = true;
                k.j();
                break;
            case 6:
                meb mebVar7 = this.b;
                String str6 = this.c;
                mebVar7.dismiss();
                m31.u(mebVar7.getContext(), "https://" + pq7.v1(mebVar7.a).S2 + "/" + str6);
                break;
            case 7:
                meb mebVar8 = this.b;
                String str7 = this.c;
                m31.w(mebVar8.getContext(), pq7.v1(mebVar8.a).r4.V1.f + str7, false);
                break;
            default:
                meb mebVar9 = this.b;
                String str8 = this.c;
                m31.w(mebVar9.getContext(), pq7.v1(mebVar9.a).r4.V1.f + str8, false);
                break;
        }
    }
}
