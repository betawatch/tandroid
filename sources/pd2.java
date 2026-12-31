// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class pd2 extends vb9 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ Object e;

    public /* synthetic */ pd2(byte b, Context context, Object obj) {
        this.c = b;
        this.e = obj;
        this.d = context;
    }

    @Override // vb9
    public final int b() {
        switch (this.c) {
            case 0:
                qd2 qd2Var = (qd2) this.e;
                return (!qd2Var.d.isEmpty() ? qd2Var.n.size() + 1 : 0) + 2;
            default:
                return 14;
        }
    }

    @Override // vb9
    public final int d(int i) {
        switch (this.c) {
            case 0:
                if (i == 0) {
                    return 3;
                }
                if (i == 1) {
                    return 0;
                }
                return i != 2 ? 2 : 1;
            default:
                return super.d(i);
        }
    }

    @Override // vb9
    public final void t(rc9 rc9Var, int i) {
        int i2;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                View view = rc9Var.a;
                qd2 qd2Var = (qd2) obj;
                int d = d(i);
                if (d == 0) {
                    hse hseVar = (hse) view;
                    bwe.X(hseVar.getTextView(), ave.v6, null);
                    int i3 = qd2Var.s;
                    if (i3 != 1) {
                        if (i3 != 0) {
                            if (i3 == 2) {
                                hseVar.setText(rf6.M0(2131751352, null));
                                break;
                            }
                        } else {
                            hseVar.setText(rf6.M0(2131751082, null));
                            break;
                        }
                    } else {
                        hseVar.setText(rf6.M0(2131751070, null));
                        break;
                    }
                } else if (d == 1) {
                    ((xi5) view).setText(rf6.M0(2131747354, null));
                    break;
                } else if (d == 2) {
                    blb blbVar = (blb) qd2Var.n.get(i - 3);
                    boolean contains = qd2Var.d.contains(blbVar.reaction);
                    i2 = ((e) qd2Var).currentAccount;
                    ((uc0) view).a(blbVar, contains, i2);
                    break;
                }
                break;
            default:
                h18 h18Var = (h18) rc9Var.a;
                i18 i18Var = (i18) obj;
                h18Var.getLayoutParams().height = ((i18Var.getHeight() - i18Var.getPaddingTop()) - i18Var.getPaddingBottom()) / 2;
                jc8 jc8Var = i18Var.l3;
                if (jc8Var != null) {
                    h18Var.a = jc8Var.b(i);
                    h18Var.invalidate();
                    h18Var.b = i18Var.k3 == i ? 1.0f : 0.0f;
                    h18Var.invalidate();
                    break;
                }
                break;
        }
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                qd2 qd2Var = (qd2) obj;
                if (i == 0) {
                    return new bb9(new hse(context));
                }
                if (i == 1) {
                    return new bb9(new xi5(context, 23));
                }
                if (i != 3) {
                    return new bb9(new uc0(context, false, false));
                }
                FrameLayout frameLayout = new FrameLayout(context);
                pm.F2(qd2Var.r);
                frameLayout.addView(qd2Var.r);
                frameLayout.setLayoutParams(new dc9(-1, -2));
                return new bb9(frameLayout);
            default:
                return new bb9(new h18((i18) obj, context));
        }
    }
}
