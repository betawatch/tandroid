// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class bt1 extends r4a {
    public final /* synthetic */ byte M;
    public final /* synthetic */ uv7 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bt1(uv7 uv7Var, Context context, e eVar, int i, long j, wie wieVar, byte b) {
        super(context, eVar, i, j, wieVar);
        this.M = b;
        this.N = uv7Var;
    }

    @Override // r4a
    public final void b(boolean z) {
        byte b = this.M;
        uv7 uv7Var = this.N;
        switch (b) {
            case 0:
                yv1 yv1Var = (yv1) uv7Var;
                yv1Var.M5();
                yv1Var.K5();
                it1 it1Var = yv1Var.fc;
                if (it1Var != null) {
                    it1Var.setTranslationY(yv1Var.ca + getCurrentHeight());
                }
                if (z) {
                    yv1Var.ma = true;
                    yv1Var.hd();
                    break;
                }
                break;
            default:
                zoa zoaVar = ((uqa) uv7Var).z0;
                zoaVar.setAlpha(1.0f - this.I);
                zoaVar.setPivotX(zoaVar.getWidth() / 2.0f);
                zoaVar.setScaleX(((1.0f - this.I) * 0.2f) + 0.8f);
                zoaVar.setPivotY(nm.M(48.0f));
                zoaVar.setScaleY(((1.0f - this.I) * 0.2f) + 0.8f);
                break;
        }
    }

    @Override // r4a
    public final boolean f(id9 id9Var) {
        int i;
        gpa gpaVar;
        byte b = this.M;
        uv7 uv7Var = this.N;
        switch (b) {
            case 0:
                yv1 yv1Var = (yv1) uv7Var;
                yv1Var.J3 = id9Var;
                yv1Var.K3 = id9Var != null;
                if (id9Var == null) {
                    sy6 mediaDataController = yv1Var.getMediaDataController();
                    mediaDataController.c1.clear();
                    mediaDataController.d1.clear();
                    mediaDataController.e1.clear();
                    yv1Var.Wb(false);
                    yv1Var.Gd(0, 0, -1);
                }
                yv1Var.Jd();
                yv1Var.wd();
                yv1Var.M3 = yv1Var.o0.getSearchField().getText().toString();
                sy6 mediaDataController2 = yv1Var.getMediaDataController();
                String str = yv1Var.M3;
                long j = yv1Var.q6;
                long j2 = yv1Var.i7;
                i = ((e) yv1Var).classGuid;
                mediaDataController2.b2(str, j, j2, i, 0, yv1Var.w4, false, yv1Var.H3, yv1Var.I3, (TextUtils.isEmpty(yv1Var.M3) && yv1Var.J3 == null) ? false : true, yv1Var.J3);
                nm.x1(yv1Var.o0.getSearchField());
                return true;
            default:
                uqa uqaVar = (uqa) uv7Var;
                r7 r7Var = uqaVar.e0;
                if (r7Var == null) {
                    return false;
                }
                uqaVar.N0 = id9Var;
                String obj = r7Var.getSearchField().getText().toString();
                uqaVar.L0 = (obj.length() == 0 && uqaVar.N0 == null) ? false : true;
                uqaVar.E1(false);
                int i2 = uqaVar.b0[0].y;
                if (i2 == 11) {
                    hqa hqaVar = uqaVar.L;
                    if (hqaVar != null) {
                        hqaVar.E(uqaVar.N0, obj);
                    }
                    nm.x1(r7Var.getSearchField());
                } else if (i2 == 12 && (gpaVar = uqaVar.M) != null) {
                    vh1 vh1Var = gpaVar.a;
                    bt1 bt1Var = vh1Var.H1;
                    if (bt1Var != null) {
                        bt1Var.e(id9Var, true);
                    }
                    boolean z = (TextUtils.isEmpty(vh1Var.M3) && vh1Var.J3 == null) ? false : true;
                    vh1Var.L3 = z;
                    vh1Var.v0 = z;
                    vh1Var.fd(false);
                    vh1Var.Jd();
                }
                return true;
        }
    }

    @Override // r4a
    public final void h(boolean z) {
        byte b = this.M;
        boolean z2 = false;
        uv7 uv7Var = this.N;
        switch (b) {
            case 0:
                super.h(z);
                yv1 yv1Var = (yv1) uv7Var;
                r7 r7Var = yv1Var.o0;
                if (r7Var != null && r7Var.w() && a() && yv1Var.N3 == null) {
                    z2 = true;
                }
                g(z2);
                break;
            default:
                super.h(z);
                uqa uqaVar = (uqa) uv7Var;
                bt1 bt1Var = uqaVar.A0;
                if (uqaVar.M0 && ((uqaVar.getSelectedTab() == 11 || uqaVar.getSelectedTab() == 12) && bt1Var.a())) {
                    z2 = true;
                }
                g(z2);
                r7 r7Var2 = uqaVar.d0;
                if (r7Var2 != null) {
                    int i = (a() && uqaVar.k1.getUserConfig().p()) ? R.drawable.navbar_search_tag : R.drawable.outline_header_search;
                    sa9 sa9Var = r7Var2.y;
                    if (sa9Var != null && r7Var2.H != i) {
                        if (z) {
                            r7Var2.H = i;
                            nm.Q3(sa9Var, i);
                        } else {
                            r7Var2.H = i;
                            sa9Var.setImageResource(i);
                        }
                    }
                }
                r7 r7Var3 = uqaVar.e0;
                if (r7Var3 != null) {
                    r7Var3.setSearchFieldHint(ki6.M0((bt1Var != null && bt1Var.a() && uqaVar.getSelectedTab() == 11) ? 2131745430 : 2131745398, null));
                    break;
                }
                break;
        }
    }
}
