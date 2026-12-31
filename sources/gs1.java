// default package

import android.content.Context;
import android.text.TextUtils;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class gs1 extends n0a {
    public final /* synthetic */ byte M;
    public final /* synthetic */ ss7 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gs1(ss7 ss7Var, Context context, e eVar, int i, long j, wue wueVar, byte b) {
        super(context, eVar, i, j, wueVar);
        this.M = b;
        this.N = ss7Var;
    }

    @Override // n0a
    public final void b(boolean z) {
        byte b = this.M;
        ss7 ss7Var = this.N;
        switch (b) {
            case 0:
                wu1 wu1Var = (wu1) ss7Var;
                wu1Var.M5();
                wu1Var.K5();
                ms1 ms1Var = wu1Var.fc;
                if (ms1Var != null) {
                    ms1Var.setTranslationY(wu1Var.ca + getCurrentHeight());
                }
                if (z) {
                    wu1Var.ma = true;
                    wu1Var.jd();
                    break;
                }
                break;
            default:
                eka ekaVar = ((tla) ss7Var).z0;
                ekaVar.setAlpha(1.0f - this.I);
                ekaVar.setPivotX(ekaVar.getWidth() / 2.0f);
                ekaVar.setScaleX(((1.0f - this.I) * 0.2f) + 0.8f);
                ekaVar.setPivotY(pm.M(48.0f));
                ekaVar.setScaleY(((1.0f - this.I) * 0.2f) + 0.8f);
                break;
        }
    }

    @Override // n0a
    public final boolean f(p99 p99Var) {
        int i;
        kka kkaVar;
        byte b = this.M;
        ss7 ss7Var = this.N;
        switch (b) {
            case 0:
                wu1 wu1Var = (wu1) ss7Var;
                wu1Var.J3 = p99Var;
                wu1Var.K3 = p99Var != null;
                if (p99Var == null) {
                    cw6 mediaDataController = wu1Var.getMediaDataController();
                    mediaDataController.c1.clear();
                    mediaDataController.d1.clear();
                    mediaDataController.e1.clear();
                    wu1Var.Wb(false);
                    wu1Var.Id(0, 0, -1);
                }
                wu1Var.Ld();
                wu1Var.yd();
                wu1Var.M3 = wu1Var.o0.getSearchField().getText().toString();
                cw6 mediaDataController2 = wu1Var.getMediaDataController();
                String str = wu1Var.M3;
                long j = wu1Var.q6;
                long j2 = wu1Var.i7;
                i = ((e) wu1Var).classGuid;
                mediaDataController2.b2(str, j, j2, i, 0, wu1Var.w4, false, wu1Var.H3, wu1Var.I3, (TextUtils.isEmpty(wu1Var.M3) && wu1Var.J3 == null) ? false : true, wu1Var.J3);
                pm.x1(wu1Var.o0.getSearchField());
                return true;
            default:
                tla tlaVar = (tla) ss7Var;
                t7 t7Var = tlaVar.e0;
                if (t7Var == null) {
                    return false;
                }
                tlaVar.N0 = p99Var;
                String obj = t7Var.getSearchField().getText().toString();
                tlaVar.L0 = (obj.length() == 0 && tlaVar.N0 == null) ? false : true;
                tlaVar.E1(false);
                int i2 = tlaVar.b0[0].y;
                if (i2 == 11) {
                    hla hlaVar = tlaVar.L;
                    if (hlaVar != null) {
                        hlaVar.E(tlaVar.N0, obj);
                    }
                    pm.x1(t7Var.getSearchField());
                } else if (i2 == 12 && (kkaVar = tlaVar.M) != null) {
                    hh1 hh1Var = kkaVar.a;
                    gs1 gs1Var = hh1Var.H1;
                    if (gs1Var != null) {
                        gs1Var.e(p99Var, true);
                    }
                    boolean z = (TextUtils.isEmpty(hh1Var.M3) && hh1Var.J3 == null) ? false : true;
                    hh1Var.L3 = z;
                    hh1Var.v0 = z;
                    hh1Var.hd(false);
                    hh1Var.Ld();
                }
                return true;
        }
    }

    @Override // n0a
    public final void h(boolean z) {
        byte b = this.M;
        boolean z2 = false;
        ss7 ss7Var = this.N;
        switch (b) {
            case 0:
                super.h(z);
                wu1 wu1Var = (wu1) ss7Var;
                t7 t7Var = wu1Var.o0;
                if (t7Var != null && t7Var.w() && a() && wu1Var.N3 == null) {
                    z2 = true;
                }
                g(z2);
                break;
            default:
                super.h(z);
                tla tlaVar = (tla) ss7Var;
                gs1 gs1Var = tlaVar.A0;
                if (tlaVar.M0 && ((tlaVar.getSelectedTab() == 11 || tlaVar.getSelectedTab() == 12) && gs1Var.a())) {
                    z2 = true;
                }
                g(z2);
                t7 t7Var2 = tlaVar.d0;
                if (t7Var2 != null) {
                    int i = (a() && tlaVar.k1.getUserConfig().p()) ? R.drawable.navbar_search_tag : R.drawable.outline_header_search;
                    d79 d79Var = t7Var2.y;
                    if (d79Var != null && t7Var2.H != i) {
                        if (z) {
                            t7Var2.H = i;
                            pm.Q3(d79Var, i);
                        } else {
                            t7Var2.H = i;
                            d79Var.setImageResource(i);
                        }
                    }
                }
                t7 t7Var3 = tlaVar.e0;
                if (t7Var3 != null) {
                    t7Var3.setSearchFieldHint(rf6.M0((gs1Var != null && gs1Var.a() && tlaVar.getSelectedTab() == 11) ? 2131745397 : 2131745365, null));
                    break;
                }
                break;
        }
    }
}
