// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class dt1 extends m6a {
    public final /* synthetic */ byte M;
    public final /* synthetic */ ax7 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dt1(ax7 ax7Var, Context context, e eVar, int i, long j, ule uleVar, byte b) {
        super(context, eVar, i, j, uleVar);
        this.M = b;
        this.N = ax7Var;
    }

    @Override // m6a
    public final void b(boolean z) {
        byte b = this.M;
        ax7 ax7Var = this.N;
        switch (b) {
            case 0:
                yv1 yv1Var = (yv1) ax7Var;
                yv1Var.M5();
                yv1Var.K5();
                kt1 kt1Var = yv1Var.fc;
                if (kt1Var != null) {
                    kt1Var.setTranslationY(yv1Var.ca + getCurrentHeight());
                }
                if (z) {
                    yv1Var.ma = true;
                    yv1Var.jd();
                    break;
                }
                break;
            default:
                sqa sqaVar = ((nsa) ax7Var).z0;
                sqaVar.setAlpha(1.0f - this.I);
                sqaVar.setPivotX(sqaVar.getWidth() / 2.0f);
                sqaVar.setScaleX(((1.0f - this.I) * 0.2f) + 0.8f);
                sqaVar.setPivotY(nm.M(48.0f));
                sqaVar.setScaleY(((1.0f - this.I) * 0.2f) + 0.8f);
                break;
        }
    }

    @Override // m6a
    public final boolean f(af9 af9Var) {
        int i;
        zqa zqaVar;
        byte b = this.M;
        ax7 ax7Var = this.N;
        switch (b) {
            case 0:
                yv1 yv1Var = (yv1) ax7Var;
                yv1Var.J3 = af9Var;
                yv1Var.K3 = af9Var != null;
                if (af9Var == null) {
                    zz6 mediaDataController = yv1Var.getMediaDataController();
                    mediaDataController.c1.clear();
                    mediaDataController.d1.clear();
                    mediaDataController.e1.clear();
                    yv1Var.Wb(false);
                    yv1Var.Id(0, 0, -1);
                }
                yv1Var.Ld();
                yv1Var.yd();
                yv1Var.M3 = yv1Var.o0.getSearchField().getText().toString();
                zz6 mediaDataController2 = yv1Var.getMediaDataController();
                String str = yv1Var.M3;
                long j = yv1Var.q6;
                long j2 = yv1Var.i7;
                i = ((e) yv1Var).classGuid;
                mediaDataController2.b2(str, j, j2, i, 0, yv1Var.w4, false, yv1Var.H3, yv1Var.I3, (TextUtils.isEmpty(yv1Var.M3) && yv1Var.J3 == null) ? false : true, yv1Var.J3);
                nm.x1(yv1Var.o0.getSearchField());
                return true;
            default:
                nsa nsaVar = (nsa) ax7Var;
                r7 r7Var = nsaVar.e0;
                if (r7Var == null) {
                    return false;
                }
                nsaVar.N0 = af9Var;
                String obj = r7Var.getSearchField().getText().toString();
                nsaVar.L0 = (obj.length() == 0 && nsaVar.N0 == null) ? false : true;
                nsaVar.E1(false);
                int i2 = nsaVar.b0[0].y;
                if (i2 == 11) {
                    asa asaVar = nsaVar.L;
                    if (asaVar != null) {
                        asaVar.E(nsaVar.N0, obj);
                    }
                    nm.x1(r7Var.getSearchField());
                } else if (i2 == 12 && (zqaVar = nsaVar.M) != null) {
                    wh1 wh1Var = zqaVar.a;
                    dt1 dt1Var = wh1Var.H1;
                    if (dt1Var != null) {
                        dt1Var.e(af9Var, true);
                    }
                    boolean z = (TextUtils.isEmpty(wh1Var.M3) && wh1Var.J3 == null) ? false : true;
                    wh1Var.L3 = z;
                    wh1Var.v0 = z;
                    wh1Var.hd(false);
                    wh1Var.Ld();
                }
                return true;
        }
    }

    @Override // m6a
    public final void h(boolean z) {
        byte b = this.M;
        boolean z2 = false;
        ax7 ax7Var = this.N;
        switch (b) {
            case 0:
                super.h(z);
                yv1 yv1Var = (yv1) ax7Var;
                r7 r7Var = yv1Var.o0;
                if (r7Var != null && r7Var.w() && a() && yv1Var.N3 == null) {
                    z2 = true;
                }
                g(z2);
                break;
            default:
                super.h(z);
                nsa nsaVar = (nsa) ax7Var;
                dt1 dt1Var = nsaVar.A0;
                if (nsaVar.M0 && ((nsaVar.getSelectedTab() == 11 || nsaVar.getSelectedTab() == 12) && dt1Var.a())) {
                    z2 = true;
                }
                g(z2);
                r7 r7Var2 = nsaVar.d0;
                if (r7Var2 != null) {
                    int i = (a() && nsaVar.k1.getUserConfig().p()) ? R.drawable.navbar_search_tag : R.drawable.outline_header_search;
                    lc9 lc9Var = r7Var2.y;
                    if (lc9Var != null && r7Var2.H != i) {
                        if (z) {
                            r7Var2.H = i;
                            nm.Q3(lc9Var, i);
                        } else {
                            r7Var2.H = i;
                            lc9Var.setImageResource(i);
                        }
                    }
                }
                r7 r7Var3 = nsaVar.e0;
                if (r7Var3 != null) {
                    r7Var3.setSearchFieldHint(fj6.M0((dt1Var != null && dt1Var.a() && nsaVar.getSelectedTab() == 11) ? 2131745397 : 2131745365, null));
                    break;
                }
                break;
        }
    }
}
